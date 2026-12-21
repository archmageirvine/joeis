package irvine.oeis.a338;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A338247 Inverse permutation to A338245.
 * @author Gregory Morse
 */
public class A338247 extends Sequence0 {

  private Z mN = Z.ZERO;

  @Override
  public Z next() {
    Z n = mN;
    mN = mN.add(1);
    // The leading balanced ternary digit is 1. In a block with k lower
    // digits, the first positive term has position (3^k + 1) / 2.
    Z place = Z.ONE;
    Z rank = Z.ZERO;
    while (n.compareTo(Z.ONE) > 0) {
      final long r = n.mod(3);
      rank = rank.add(place.multiply(r));
      n = n.add(1).divide(3);
      place = place.multiply(3);
    }
    return rank.add(place.add(n).divide2());
  }
}
