package irvine.oeis;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.triangle.IterationNumeratorTriangle;
import irvine.oeis.triangle.IterationRootSequence;
import irvine.oeis.triangle.IterationTransformTriangle;
import irvine.oeis.triangle.TruncatedIterationTriangle;
import junit.framework.TestCase;

/**
 * Tests for row and diagonal transforms of successive iterations.
 * @author Gregory Morse
 */
public class IterationTransformTriangleTest extends TestCase {

  public void testGeometricSeries() {
    final IterationTransformTriangle rows =
      new IterationTransformTriangle(0, IterationTransformTriangle.Mode.ROW_TO_DIAGONAL, n -> Z.ONE);
    final IterationTransformTriangle shift =
      new IterationTransformTriangle(0, IterationTransformTriangle.Mode.DIAGONAL_SHIFT, n -> Z.ONE);
    assertEquals(Z.THREE.pow(18), shift.iterationCoefficient(3, 19));
    for (int n = 0; n <= 18; ++n) {
      for (int k = 0; k <= n; ++k) {
        final Z b = Binomial.binomial(n, k);
        assertEquals(b.multiply(Z.valueOf(n).pow(n - k)), rows.get(n, k));
        final int d = n - k;
        assertEquals(d <= 1 ? b : b.multiply(Z.valueOf(d + 1).pow(d - 1)), shift.get(n, k));
        assertEquals(Z.valueOf(k).pow(n), shift.iterationCoefficient(k, n + 1));
      }
    }
  }

  public void testPrescribedFirstColumn() {
    final IterationTransformTriangle tuned = new IterationTransformTriangle(0, n -> Z.valueOf(n).pow(n));
    final IterationTransformTriangle direct =
      new IterationTransformTriangle(0, IterationTransformTriangle.Mode.DIAGONAL_SHIFT, n -> tuned.rootCoefficient(n + 1L));
    for (int n = 0; n <= 12; ++n) {
      assertEquals(Z.valueOf(n).pow(n), direct.get(n, 0));
      for (int k = 0; k <= n; ++k) {
        assertEquals(tuned.get(n, k), direct.get(n, k));
      }
    }
  }

  public void testFiniteAndTruncatedIteration() {
    final Sequence full = new PolynomialIterationSequence(0, 1, 1);
    for (final long value : new long[] {1, 1, 1, 1, 2, 2, 1}) {
      assertEquals(Z.valueOf(value), full.next());
    }
    final IterationTransformTriangle shift =
      new IterationTransformTriangle(0, IterationTransformTriangle.Mode.DIAGONAL_SHIFT, k -> k == 1 ? Z.ONE : Z.ZERO);
    final TruncatedIterationTriangle truncated = new TruncatedIterationTriangle(1, shift);
    for (int n = 0; n <= 14; ++n) {
      assertEquals(shift.get(n, 0), truncated.diagonal(n));
    }
  }

  public void testRootFromPreviousDiagonal() {
    final IterationRootSequence root = new IterationRootSequence((n, iterate) -> iterate.apply(n - 1, n - 1));
    for (final long value : new long[] {1, 1, 2, 12, 138, 2370}) {
      assertEquals(Z.valueOf(value), root.next());
    }
  }

  public void testShiftedTruncationAndNumerator() {
    final IterationTransformTriangle shift =
      new IterationTransformTriangle(0, IterationTransformTriangle.Mode.DIAGONAL_SHIFT, k -> k == 1 ? Z.ONE : Z.ZERO);
    final TruncatedIterationTriangle truncated = new TruncatedIterationTriangle(2, shift, 1);
    assertEquals(Z.ONE, truncated.get(1, 0));
    assertEquals(Z.TWO, truncated.get(1, 1));
    assertEquals(Z.valueOf(4), truncated.get(2, 1));
    assertEquals(Z.TWO.negate(), shift.inverseDiagonal(2).apply(3L));
    final IterationNumeratorTriangle numerator = new IterationNumeratorTriangle(0, shift, 0);
    for (int k = 0; k <= 3; ++k) {
      assertEquals(Z.valueOf(new int[] {0, 0, 1, 5}[k]), numerator.get(3, k));
    }
  }
}
