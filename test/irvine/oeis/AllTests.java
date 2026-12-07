package irvine.oeis;

import junit.framework.Test;
import junit.framework.TestSuite;

/**
 * Test class for all tests in this directory.
 * @author Sean A. Irvine
 */
public class AllTests extends TestSuite {

  public static Test suite() {
    final TestSuite suite = new TestSuite();
    suite.addTestSuite(ArithmeticDerivativePreimagesTest.class);
    suite.addTestSuite(BinaryBijectionTest.class);
    suite.addTestSuite(BinaryPolynomialSequenceTest.class);
    suite.addTestSuite(BinaryRemultiplicationSequenceTest.class);
    suite.addTestSuite(BinaryTripleGridTest.class);
    suite.addTestSuite(BinaryWordFamiliesTest.class);
    suite.addTestSuite(CarlitzCompositionTest.class);
    suite.addTestSuite(CarlitzDescentTest.class);
    suite.addTestSuite(CatalanLocalRulesTest.class);
    suite.addTestSuite(CatalanTraversalFamiliesTest.class);
    suite.addTestSuite(ComplementaryRatioSumSequenceTest.class);
    suite.addTestSuite(CompositionFamiliesTest.class);
    suite.addTestSuite(CoverageTransformsTest.class);
    suite.addTestSuite(DecimalProductCountTest.class);
    suite.addTestSuite(DedekindPsiFamiliesTest.class);
    suite.addTestSuite(DiagramAndLambdaFamiliesTest.class);
    suite.addTestSuite(DiagramCountingFamiliesTest.class);
    suite.addTestSuite(DigitDivisorFamiliesTest.class);
    suite.addTestSuite(DirichletFamiliesTest.class);
    suite.addTestSuite(DivisorCountFamiliesTest.class);
    suite.addTestSuite(EqualSquareSubblockSumTest.class);
    suite.addTestSuite(EqualSquareSubblockThreeTest.class);
    suite.addTestSuite(EqualSquareSubblockTwoTest.class);
    suite.addTestSuite(EuclidMullinSequenceTest.class);
    suite.addTestSuite(ExactArithmeticFamiliesTest.class);
    suite.addTestSuite(ExponentFollowupsTest.class);
    suite.addTestSuite(FactorialBasePairsTest.class);
    suite.addTestSuite(FactorialBaseSequencesTest.class);
    suite.addTestSuite(FactorialFractionsTest.class);
    suite.addTestSuite(FactorialOneDigitFilterTest.class);
    suite.addTestSuite(FiniteSequenceTest.class);
    suite.addTestSuite(FixedSquareSubblockSumTest.class);
    suite.addTestSuite(FourColumnMarginMatrixTest.class);
    suite.addTestSuite(GridCountingTest.class);
    suite.addTestSuite(HalfMatrixMarginTest.class);
    suite.addTestSuite(HolonomicRecurrenceTest.class);
    suite.addTestSuite(KingNeighborTableTest.class);
    suite.addTestSuite(LabelledCountingFamiliesTest.class);
    suite.addTestSuite(LastDigitProductFamiliesTest.class);
    suite.addTestSuite(LeastDivisibleProductSequenceTest.class);
    suite.addTestSuite(LocalGridProfileTest.class);
    suite.addTestSuite(MobiusMatrixFamiliesTest.class);
    suite.addTestSuite(MonicIrreduciblePolynomialSequenceTest.class);
    suite.addTestSuite(NeighborPaletteReductionTest.class);
    suite.addTestSuite(NonTouchingPlacementCounterTest.class);
    suite.addTestSuite(NonTouchingPolyhexTest.class);
    suite.addTestSuite(NonTouchingPolyominoTest.class);
    suite.addTestSuite(OblongFamiliesTest.class);
    suite.addTestSuite(PartitionBisectionsTest.class);
    suite.addTestSuite(PermutationFollowupsTest.class);
    suite.addTestSuite(PowerTriangleFamiliesTest.class);
    suite.addTestSuite(PowerfulFamiliesTest.class);
    suite.addTestSuite(PrimeExponentTransformsTest.class);
    suite.addTestSuite(PrimeShiftArrayFamiliesTest.class);
    suite.addTestSuite(PrimitiveTermsFamiliesTest.class);
    suite.addTestSuite(PrimorialDigitComparisonsTest.class);
    suite.addTestSuite(PrimorialResidueRowsTest.class);
    suite.addTestSuite(RecurrentMatrixFamiliesTest.class);
    suite.addTestSuite(RecursiveTableFamiliesTest.class);
    suite.addTestSuite(RestrictedGrowthWordTest.class);
    suite.addTestSuite(SExpressionPolynomialsTest.class);
    suite.addTestSuite(SetPartitionBlockSizeSequenceTest.class);
    suite.addTestSuite(ShortChordExclusionTest.class);
    suite.addTestSuite(SmallMarginMatrixTest.class);
    suite.addTestSuite(SymmetricSquareMatrixMarginTest.class);
    suite.addTestSuite(TriangularNeighborColorCountTest.class);
    suite.addTestSuite(UniformMultisetWordTest.class);
    suite.addTestSuite(VerifiedFamiliesTest.class);
    suite.addTestSuite(WalkCubeSequenceTest.class);
    suite.addTestSuite(WindowCoveringWordTest.class);
    suite.addTest(SequenceTests.suite());
    suite.addTest(irvine.oeis.a001.AllTests.suite());
    suite.addTest(irvine.oeis.a002.AllTests.suite());
    suite.addTest(irvine.oeis.a003.AllTests.suite());
    suite.addTest(irvine.oeis.a005.AllTests.suite());
    suite.addTest(irvine.oeis.a006.AllTests.suite());
    suite.addTest(irvine.oeis.a007.AllTests.suite());
    suite.addTest(irvine.oeis.a010.AllTests.suite());
    suite.addTest(irvine.oeis.a012.AllTests.suite());
    suite.addTest(irvine.oeis.a013.AllTests.suite());
    suite.addTest(irvine.oeis.a024.AllTests.suite());
    suite.addTest(irvine.oeis.a027.AllTests.suite());
    suite.addTest(irvine.oeis.a028.AllTests.suite());
    suite.addTest(irvine.oeis.a059.AllTests.suite());
    suite.addTest(irvine.oeis.a060.AllTests.suite());
    suite.addTest(irvine.oeis.a061.AllTests.suite());
    suite.addTest(irvine.oeis.a114.AllTests.suite());
    suite.addTest(irvine.oeis.a115.AllTests.suite());
    suite.addTest(irvine.oeis.a131.AllTests.suite());
    suite.addTest(irvine.oeis.a145.AllTests.suite());
    suite.addTest(irvine.oeis.a162.AllTests.suite());
    suite.addTest(irvine.oeis.a182.AllTests.suite());
    suite.addTest(irvine.oeis.a211.AllTests.suite());
    suite.addTest(irvine.oeis.a212.AllTests.suite());
    suite.addTest(irvine.oeis.a219.AllTests.suite());
    suite.addTest(irvine.oeis.a276.AllTests.suite());
    suite.addTest(irvine.oeis.a307.AllTests.suite());
    suite.addTest(irvine.oeis.a308.AllTests.suite());
    suite.addTest(irvine.oeis.a342.AllTests.suite());
    suite.addTest(irvine.oeis.a374.AllTests.suite());
    suite.addTest(irvine.oeis.base.AllTests.suite());
    suite.addTest(irvine.oeis.cons.AllTests.suite());
    suite.addTest(irvine.oeis.transform.AllTests.suite());
    suite.addTest(irvine.oeis.triangle.AllTests.suite());
    return suite;
  }

  public static void main(final String[] args) {
    junit.textui.TestRunner.run(suite());
  }
}
