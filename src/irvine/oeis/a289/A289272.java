package irvine.oeis.a289;

import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.Sequence0;
import irvine.oeis.a246.A246655;

/**
 * A289272 Inverse to A289271.
 * @author Gregory Morse
 */
public class A289272 extends Sequence0 {

  private final DirectSequence mPowers = DirectSequence.forceCreate(1, new A246655());
  private Z mN = Z.NEG_ONE;

  /**
   * Decode the binary representation of a prime factorization.
   * @param n nonnegative encoded value
   * @return positive integer
   */
  public Z decode(final Z n) {
    Z res = Z.ONE;
    int bit = 0;
    for (int i = 1; bit < n.bitLength(); ++i) {
      final Z q = mPowers.a(i);
      if (res.gcd(q).isOne()) {
        if (n.testBit(bit)) {
          res = res.multiply(q);
        }
        ++bit;
      }
    }
    return res;
  }

  @Override
  public Z next() {
    mN = mN.add(1);
    return decode(mN);
  }
}
