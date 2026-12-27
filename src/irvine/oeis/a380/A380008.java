package irvine.oeis.a380;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A380008 Numbers t whose binary expansion Sum 2^e_i has exponents e_i which are odious numbers (A000069).
 * @author Gregory Morse
 */
public class A380008 extends Sequence0 {

  private final int mParity;
  private Z mN = Z.NEG_ONE;

  protected A380008(final int parity) {
    mParity = parity;
  }

  @Override
  public Z next() {
    mN = mN.add(1);
    Z res = Z.ZERO;
    for (int k = 0; k < mN.bitLength(); ++k) {
      if (mN.testBit(k)) {
        // Exactly one of 2k and 2k+1 has the requested popcount parity.
        res = res.setBit(2 * k + ((Integer.bitCount(k) ^ mParity) & 1));
      }
    }
    return res;
  }

  /** Construct the sequence. */
  public A380008() {
    this(1);
  }
}
