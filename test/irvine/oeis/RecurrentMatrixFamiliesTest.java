package irvine.oeis;

import irvine.math.z.Z;
import irvine.oeis.a101.A101897;
import irvine.oeis.a105.A105535;
import irvine.oeis.a105.A105537;
import irvine.oeis.a113.A113081;
import irvine.oeis.a118.A118032;
import irvine.oeis.a118.A118040;
import irvine.oeis.a126.A126462;
import irvine.oeis.a126.A126463;
import irvine.oeis.a134.A134049;
import irvine.oeis.triangle.UpwardShiftProductTriangle;
import junit.framework.TestCase;

/**
 * Structural checks of the recurrent matrix families.
 * @author Gregory Morse
 */
public class RecurrentMatrixFamiliesTest extends TestCase {

  public void testDiagonalBisection() {
    final A118032 triangle = new A118032();
    final A118040 square = new A118040();
    final UpwardShiftProductTriangle odd = new UpwardShiftProductTriangle(new A118032());
    for (int k = 0; k < 136; ++k) {
      triangle.next();
    }
    for (int n = 0; n < 8; ++n) {
      for (int k = 0; k <= n; ++k) {
        assertEquals(triangle.get(2 * n - k, k), square.next());
        assertEquals(triangle.get(2 * n + 1 - k, k), odd.next());
      }
    }
  }

  public void testNonUnitMatrixPower() {
    final A105535 matrix = new A105535();
    final A105537 square = new A105537();
    for (int k = 0; k < 15; ++k) {
      matrix.next();
      square.next();
    }
    assertEquals(Z.TWO, matrix.get(4, 4));
    assertEquals(Z.FOUR, square.get(4, 4));
  }

  private static long threeTournament(final int depth, final int label) {
    if (depth == 0) {
      return 1;
    }
    long count = 0;
    for (int child = label + 2; child <= 3 * label; child += 2) {
      count += threeTournament(depth - 1, child);
    }
    return count;
  }

  public void testTournamentTable() {
    final A113081 table = new A113081();
    for (int d = 0; d < 8; ++d) {
      for (int label = 0; label <= d; ++label) {
        assertEquals(Z.valueOf(threeTournament(d - label, label)), table.next());
      }
    }
  }

  public void testZeroSums() {
    final A101897 triangle = new A101897();
    assertEquals(Z.ONE, triangle.next());
    for (int n = 1; n <= 10; ++n) {
      Z sum = Z.ZERO;
      for (int k = 0; k <= n; ++k) {
        sum = sum.add(triangle.next());
      }
      assertEquals(Z.ZERO, sum);
    }
  }

  public void testSubpartitionBoundsAndRationalRoot() {
    final A126462 column2 = new A126462();
    final A126463 column3 = new A126463();
    for (int k = 0; k < 2; ++k) {
      assertEquals(Z.ONE, column2.next());
      assertEquals(Z.ONE, column3.next());
    }
    assertEquals(Z.SIX, column2.next());
    assertEquals(Z.TEN, column3.next());
    final A134049 root = new A134049();
    for (final long value : new long[] {1, 1, 1, 3, 4, 1, 23, 40, 16, 1}) {
      assertEquals(Z.valueOf(value), root.next());
    }
  }
}
