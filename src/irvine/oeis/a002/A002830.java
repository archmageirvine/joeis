package irvine.oeis.a002;

import irvine.math.function.Functions;
import irvine.math.partition.IntegerPartition;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A002830 Number of 3-edge-colored trivalent graphs with 2n nodes.
 * @author Sean A. Irvine
 */
public class A002830 extends Sequence0 {

  private int mN = -2;

  // A cycle can match internally at opposite points (even length only),
  // or match another cycle of equal length with any cyclic shift.
  private Z fixed(final int[] p) {
    Z count = Z.ONE;
    for (int i = 0; i < p.length;) {
      final int len = p[i];
      Z prev = Z.ZERO;
      Z ways = Z.ONE;
      final int start = i;
      while (i < p.length && p[i] == len) {
        final Z paired = prev.multiply((long) (i - start) * len);
        prev = ways;
        ways = (len & 1) == 0 ? ways.add(paired) : paired;
        ++i;
      }
      count = count.multiply(ways);
    }
    return count;
  }

  @Override
  public Z next() {
    mN += 2;
    if (mN == 0) {
      return Z.ONE;
    }
    // Burnside on ordered triples of perfect matchings, one per color.
    final IntegerPartition part = new IntegerPartition(mN);
    Z sum = Z.ZERO;
    int[] p;
    while ((p = part.next()) != null) {
      final Z f = fixed(p);
      if (!f.isZero()) {
        sum = sum.add(IntegerPartition.permCount(p).multiply(f.pow(3)));
      }
    }
    return sum.divide(Functions.FACTORIAL.z(mN));
  }
}
