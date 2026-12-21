package irvine.oeis.a326;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A326648 Number of colored integer partitions of n using all colors of an initial interval of the color palette such that each block of part i with multiplicity j has a pattern of i*j distinct colors in increasing order.
 * @author Gregory Morse
 */
public class A326648 extends Sequence0 {

  private final A326616 mTable = new A326616();
  private int mN = -1;

  @Override
  public Z next() {
    final Integer[] range = mTable.getColumnRange(++mN);
    Z sum = Z.ZERO;
    for (int k = range[0]; k <= range[1]; ++k) {
      sum = sum.add(mTable.a(mN, k));
    }
    return sum;
  }
}
