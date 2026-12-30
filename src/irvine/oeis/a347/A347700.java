package irvine.oeis.a347;

import irvine.math.function.Functions;
import irvine.math.partition.IntegerPartition;
import irvine.math.z.Z;
import irvine.oeis.triangle.BaseTriangle;

/**
 * A347700 Triangle read by rows: For n &gt;= 1, 0 &lt;= k &lt;= n-1, T(n,k) is Sharp's function w_n(k) arising in the calculation of the number of vacuously transitive relations on n points.
 * @author Gregory Morse
 */
public class A347700 extends BaseTriangle {

  /** Construct the sequence. */
  public A347700() {
    super(1, 1, 0);
  }

  @Override
  public Z triangleElement(final int n, final int k) {
    if (k == 0) {
      return Z.valueOf(n + 1);
    }
    // As in A005747, require nonempty columns. Each cycle of either
    // permutation also has a free choice of whether its points have loops.
    final IntegerPartition rows = new IntegerPartition(k);
    int[] r;
    Z sum = Z.ZERO;
    while ((r = rows.next()) != null) {
      final Z weight = IntegerPartition.permCount(r).shiftLeft(r.length);
      final IntegerPartition cols = new IntegerPartition(n - k);
      int[] c;
      while ((c = cols.next()) != null) {
        Z prod = IntegerPartition.permCount(c).shiftLeft(c.length);
        for (final int i : c) {
          int orbits = 0;
          for (final int j : r) {
            orbits += Functions.GCD.i(i, j);
          }
          prod = prod.multiply(Z.ONE.shiftLeft(orbits).subtract(1));
        }
        sum = sum.add(weight.multiply(prod));
      }
    }
    return sum.divide(Functions.FACTORIAL.z(k)).divide(Functions.FACTORIAL.z(n - k));
  }
}
