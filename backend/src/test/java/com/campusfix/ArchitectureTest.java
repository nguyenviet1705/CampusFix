package com.campusfix;

import com.tngtech.archunit.core.importer.ImportOption;
import com.tngtech.archunit.junit.AnalyzeClasses;
import com.tngtech.archunit.junit.ArchTest;
import com.tngtech.archunit.lang.ArchRule;

import static com.tngtech.archunit.lang.syntax.ArchRuleDefinition.classes;
import static com.tngtech.archunit.lang.syntax.ArchRuleDefinition.noClasses;
import static com.tngtech.archunit.library.dependencies.SlicesRuleDefinition.slices;
import static com.tngtech.archunit.core.domain.JavaClass.Predicates.resideInAPackage;

@AnalyzeClasses(packages = "com.campusfix", importOptions = ImportOption.DoNotIncludeTests.class)
class ArchitectureTest {
    @ArchTest
    static final ArchRule domainIsIndependent = classes().that()
            .resideInAPackage("..domain..")
            .should().onlyDependOnClassesThat().resideInAnyPackage("java.lang..", "java.util..", "..domain..");

    @ArchTest
    static final ArchRule applicationIsIndependent = classes().that()
            .resideInAPackage("..application..")
            .should().onlyDependOnClassesThat()
            .resideInAnyPackage("java.lang..", "java.util..", "..domain..", "..application..");

    @ArchTest
    static final ArchRule webUsesInboundPorts = classes().that()
            .resideInAPackage("..adapter.in.web..")
            .should().onlyDependOnClassesThat().resideInAnyPackage(
                    "java.lang..", "java.util..", "org.springframework.web..", "jakarta.validation..",
                    "..adapter.in.web..", "..application.port.in..", "..domain..");

    @ArchTest
    static final ArchRule persistenceAdapterImplementsOutboundPort = classes().that()
            .resideInAPackage("..adapter.out.persistence..")
            .and().haveSimpleNameEndingWith("Repository")
            .should().implement(resideInAPackage("..application.port.out.."));

    @ArchTest
    static final ArchRule adaptersDoNotUseConfiguration = noClasses().that()
            .resideInAPackage("..adapter..")
            .should().dependOnClassesThat().resideInAPackage("..infrastructure..");

    @ArchTest
    static final ArchRule packagesAreAcyclic =
            slices().matching("com.campusfix.(*)..").should().beFreeOfCycles();
}
