package irvine.oeis.a241;

import irvine.math.function.Functions;
import irvine.math.partition.IntegerPartition;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A241956 Number of inequivalent m X n binary matrices, where equivalence means permutations of rows or columns. Presented in diagonal order, with (m,n) = (1,1), (1,2), (2,1), (1,3), (2,2), (3,1), ... .
 * @author Gregory Morse
 */
public class A241956 extends LambdaTriangle {

  /**
   * Count matrices with labeled symbols up to row and column permutations.
   * @param n number of rows
   * @param m number of columns
   * @param q alphabet size
   * @return number of orbits
   */
  public static Z count(final int n, final int m, final int q) {
    if (n == 0 || m == 0) {
      return Z.ONE;
    }
    if (q <= 1) {
      return Z.valueOf(q);
    }
    final int rows = Math.max(n, m);
    final int cols = Math.min(n, m);
    final IntegerPartition parts = new IntegerPartition(cols);
    final Z[] fixed = new Z[rows + 1];
    final Z[] sets = new Z[rows + 1];
    sets[0] = Z.ONE;
    Z total = Z.ZERO;
    int[] p;
    while ((p = parts.next()) != null) {
      // Evaluate the row multiset cycle index for this column permutation.
      for (int i = 1; i <= rows; ++i) {
        int cycles = 0;
        for (final int d : p) {
          cycles += Functions.GCD.i(i, d);
        }
        fixed[i] = Z.valueOf(q).pow(cycles);
        Z sum = Z.ZERO;
        for (int j = 1; j <= i; ++j) {
          sum = sum.add(fixed[j].multiply(sets[i - j]));
        }
        sets[i] = sum.divide(i);
      }
      total = total.add(sets[rows].multiply(IntegerPartition.permCount(p)));
    }
    return total.divide(Functions.FACTORIAL.z(cols));
  }

  /** Construct the sequence. */
  public A241956() {
    super(1, (n, k) -> count(k + 1, n - k + 1, 2));
  }
}
