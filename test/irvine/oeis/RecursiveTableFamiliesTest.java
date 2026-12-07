package irvine.oeis;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.a124.A124460;
import irvine.oeis.a124.A124469;
import irvine.oeis.a124.A124530;
import irvine.oeis.a124.A124540;
import irvine.oeis.a124.A124550;
import irvine.oeis.a124.A124560;
import irvine.oeis.a125.A125781;
import irvine.oeis.a128.A128570;
import junit.framework.TestCase;

/**
 * Check recursive tables by ordinary truncated products and explicitly formed rows.
 * @author Gregory Morse
 */
public class RecursiveTableFamiliesTest extends TestCase {

  private static Z[] zeros(final int length) {
    final Z[] row = new Z[length];
    Arrays.fill(row, Z.ZERO);
    return row;
  }

  private static Z[] power(final Z[] row, final int exponent) {
    Z[] res = zeros(row.length);
    res[0] = Z.ONE;
    for (int e = 0; e < exponent; ++e) {
      final Z[] p = zeros(row.length);
      for (int k = 0; k < p.length; ++k) {
        for (int j = 0; j <= k; ++j) {
          p[k] = p[k].add(row[j].multiply(res[k - j]));
        }
      }
      res = p;
    }
    return res;
  }

  private static Z[] recursiveRow(final int mode, final int row, final int length) {
    final Z[] result = zeros(length);
    if (row == 0) {
      Arrays.fill(result, Z.ONE);
      return result;
    }
    result[0] = Z.ONE;
    if (mode == 0) {
      final Z[] ones = zeros(length);
      Arrays.fill(ones, Z.ONE);
      System.arraycopy(power(ones, row), 0, result, 0, length);
    }
    for (int k = 1; k < length; ++k) {
      final int exponent = mode == 0 ? row : row * k;
      final Z[] r = power(recursiveRow(mode, mode == 2 ? row * k : k, length - k), exponent);
      for (int j = 0; j < r.length; ++j) {
        result[j + k] = result[j + k].add(r[j]);
      }
    }
    return result;
  }

  public void testRecursivePowers() {
    final A124460 a = new A124460();
    final A124530 b = new A124530();
    final A124540 c = new A124540();
    final A124560 d = new A124560();
    final A124550 e = new A124550();
    for (int n = 0; n <= 4; ++n) {
      final Z[] w = recursiveRow(0, n, 5);
      final Z[] s = recursiveRow(1, n, 5);
      final Z[] v = recursiveRow(2, n, 5);
      final Z[] t = power(s, n);
      final Z[] u = power(v, n);
      for (int k = 0; k < 5; ++k) {
        assertEquals(w[k], a.a(n, k));
        assertEquals(s[k], b.a(n, k));
        assertEquals(t[k], c.a(n, k));
        assertEquals(v[k], d.a(n, k));
        assertEquals(u[k], e.a(n, k));
      }
    }
  }

  public void testDeletingColumns() {
    final A125781 table = new A125781();
    List<Z> row = new ArrayList<>();
    for (int j = 0; j < 80; ++j) {
      row.add(Z.ONE);
    }
    for (int n = 0; n <= 6; ++n) {
      for (int j = 0; j < 8; ++j) {
        assertEquals(row.get(j), table.a(n, j));
      }
      final List<Z> next = new ArrayList<>();
      Z total = Z.ZERO;
      for (int j = 0; j < row.size(); ++j) {
        boolean keep = true;
        for (int m = 2; m <= 15; ++m) {
          keep &= j != m * (m + 1) / 2 - 2;
        }
        if (keep) {
          total = total.add(row.get(j));
          next.add(total);
        }
      }
      row = next;
    }
  }

  private static Z binary(final int n, final int k) {
    if (k == 0) {
      return Z.ONE;
    }
    Z sum = Z.ZERO;
    for (int j = 0; j < k; ++j) {
      sum = sum.add(binary(n + 1, j).multiply(binary(n + 1, k - 1 - j)));
    }
    return sum.multiply(n + 1);
  }

  public void testWeightedBinaryRows() {
    final A128570 table = new A128570();
    for (int s = 0; s <= 7; ++s) {
      for (int j = 0; j <= s; ++j) {
        final Z expected = binary(s - j, j);
        assertEquals(expected, table.a(s - j, j));
        assertEquals(expected, table.next());
      }
    }
  }

  public void testInvertColumns() {
    final A124460 table = new A124460();
    final A124469 tri = new A124469();
    for (int c = 0; c <= 6; ++c) {
      for (int n = 0; n <= 8; ++n) {
        Z sum = Z.ZERO;
        for (int j = 0; j <= Math.min(n, c); ++j) {
          sum = sum.add(Binomial.binomial(n, j).multiply(tri.a(c, j)));
        }
        assertEquals(table.a(n, c), sum);
      }
    }
  }
}
