package irvine.oeis;

import java.util.Arrays;

import irvine.math.z.Z;
import irvine.oeis.a109.A109152;
import irvine.oeis.a127.A127082;
import irvine.oeis.a127.A127083;
import irvine.oeis.a132.A132870;
import irvine.oeis.triangle.RowSumSequence;
import irvine.oeis.triangle.UnitTriangularMatrix;
import junit.framework.TestCase;

/**
 * Independent small fixtures for triangular powers and published indexing.
 * @author Gregory Morse
 */
public class PowerTriangleFamiliesTest extends TestCase {

  private static final long[][] T = {{1}, {2, 1}, {5, 3, 1}, {7, 4, 6, 1}};

  private static void checkRow(final Z[] actual, final long... expected) {
    assertEquals(Arrays.toString(Arrays.stream(expected).mapToObj(Z::valueOf).toArray()), Arrays.toString(actual));
  }

  public void testPowerReconstruction() {
    final Z[] square = UnitTriangularMatrix.powerRow((n, k) -> Z.valueOf(T[n][k]), 3, 2);
    checkRow(square, 52, 26, 12, 1);
    checkRow(UnitTriangularMatrix.powerRow((n, k) -> Z.valueOf(T[n][k]), 3, -1), -5, 14, -6, 1);
    checkRow(UnitTriangularMatrix.solvePowerRow((n, k) -> Z.valueOf(T[n][k]), square, 2), 7, 4, 6, 1);
    checkRow(UnitTriangularMatrix.logarithmRow((n, k) -> Z.valueOf(T[n][k]), 3), 0, -5, 6, 0);
  }

  public void testPreviousRowAndColumnOffset() {
    final A109152 triangle = new A109152();
    for (final long value : new long[] {1, 1, 1, 2, 2, 1, 6, 4, 3, 1}) {
      assertEquals(Z.valueOf(value), triangle.next());
    }
    final RowSumSequence sums = new RowSumSequence(new A127082());
    final A127083 column = new A127083();
    assertEquals(Z.ONE, column.next());
    for (int n = 0; n < 20; ++n) {
      assertEquals(sums.next(), column.next());
    }
  }

  public void testPublishedFiniteDomain() {
    final A132870 sequence = new A132870();
    for (int n = 0; n < 465; ++n) {
      assertNotNull(sequence.next());
    }
    assertNull(sequence.next());
  }
}
