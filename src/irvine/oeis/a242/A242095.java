package irvine.oeis.a242;

import irvine.math.function.Functions;
import irvine.math.partition.IntegerPartition;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A242095 Number A(n,k) of inequivalent n X n matrices with entries from [k], where equivalence means permutations of rows or columns or the symbol set; square array A(n,k), n&gt;=0, k&gt;=0, read by antidiagonals.
 * @author Gregory Morse
 */
public class A242095 extends LambdaTriangle {

  private static Z fixed(final int rows, final int[] columns, final int[] symbols) {
    // A row is fixed by the i-th power if each column cycle can start with
    // a symbol fixed by the corresponding power around that cycle.
    final Z[] powers = new Z[rows + 1];
    final Z[] sets = new Z[rows + 1];
    sets[0] = Z.ONE;
    for (int i = 1; i <= rows; ++i) {
      Z count = Z.ONE;
      for (final int c : columns) {
        final long g = Functions.GCD.l(i, c);
        final long length = i / g * c;
        int choices = 0;
        for (final int s : symbols) {
          if (length % s == 0) {
            choices += s;
          }
        }
        count = count.multiply(Z.valueOf(choices).pow(g));
      }
      powers[i] = count;
      // Cycle index of the symmetric group on rows, evaluated recursively.
      Z sum = Z.ZERO;
      for (int j = 1; j <= i; ++j) {
        sum = sum.add(powers[j].multiply(sets[i - j]));
      }
      sets[i] = sum.divide(i);
    }
    return sets[rows];
  }

  /**
   * Count matrices up to independent permutations of rows, columns and symbols.
   * @param n number of rows
   * @param m number of columns
   * @param k number of available symbols
   * @return number of orbits
   */
  public static Z count(final int n, final int m, final int k) {
    if (n == 0 || m == 0) {
      return Z.ONE;
    }
    if (k <= 1) {
      return Z.valueOf(k);
    }
    if (k > (long) n * m) {
      return count(n, m, n * m);
    }
    final int cols = Math.min(n, m);
    final IntegerPartition col = new IntegerPartition(cols);
    Z sum = Z.ZERO;
    int[] c;
    while ((c = col.next()) != null) {
      final IntegerPartition sym = new IntegerPartition(k);
      Z inner = Z.ZERO;
      int[] s;
      while ((s = sym.next()) != null) {
        inner = inner.add(fixed(Math.max(n, m), c, s).multiply(IntegerPartition.permCount(s)));
      }
      sum = sum.add(inner.multiply(IntegerPartition.permCount(c)));
    }
    return sum.divide(Functions.FACTORIAL.z(cols)).divide(Functions.FACTORIAL.z(k));
  }

  /** Construct the sequence. */
  public A242095() {
    super(0, (n, k) -> count(k, k, n - k));
  }
}
