package irvine.oeis.a118;

import irvine.math.z.Z;

/**
 * A118463 Inverse permutation to A118462.
 * @author Gregory Morse
 */
public class A118463 extends A118462 {

  private Z mN = Z.NEG_ONE;

  @Override
  public Z next() {
    mN = mN.add(1);
    // When inserting a new largest part k, skip the partitions of the
    // partial sum that omit k. Then skip all rows of smaller total weight.
    int sum = 0;
    Z rank = Z.ZERO;
    for (int k = 1; k <= mN.bitLength(); ++k) {
      if (mN.testBit(k - 1)) {
        sum += k;
        rank = rank.add(get(sum, k - 1));
      }
    }
    for (int k = 0; k < sum; ++k) {
      rank = rank.add(get(k, k));
    }
    return rank;
  }
}
