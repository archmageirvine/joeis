package irvine.oeis.a380;

import irvine.math.function.Functions;
import irvine.math.partition.IntegerPartition;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A380630 Number of matrices with n columns, any number of distinct rows and entries in 0..2 and without an all zero row up to permutations of rows and columns.
 * @author Gregory Morse
 */
public class A380630 extends Sequence0 {

  private int mN = -1;

  @Override
  public Z next() {
    if (++mN == 0) {
      return Z.ONE;
    }
    final IntegerPartition parts = new IntegerPartition(mN);
    final int[] counts = new int[mN + 1];
    Z sum = Z.ZERO;
    int[] p;
    while ((p = parts.next()) != null) {
      IntegerPartition.toCountForm(p, counts);
      final int order = IntegerPartition.ord(counts);
      // Average fixed ternary words over powers to count orbits of rows.
      Z fixed = Z.ZERO;
      for (int i = 1; i <= order; ++i) {
        int cycles = 0;
        for (final int d : p) {
          cycles += Functions.GCD.i(i, d);
        }
        fixed = fixed.add(Z.THREE.pow(cycles));
      }
      // Choose a subset of the orbits other than the all-zero word.
      sum = sum.add(IntegerPartition.permCount(p).shiftLeft(fixed.divide(order).intValueExact() - 1));
    }
    return sum.divide(Functions.FACTORIAL.z(mN));
  }
}
