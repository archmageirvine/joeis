package irvine.oeis.a256;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A256416 Positive integers with primes p replaced by 2p and also 3p replaced by 2p, then sorted into increasing order.
 * @author Gregory Morse
 */
public class A256416 extends Sequence1 {

  private Z mN = Z.ZERO;
  private int mRemaining = 0;

  @Override
  public Z next() {
    while (mRemaining == 0) {
      mN = mN.add(1);
      if (A256415.smooth(mN).equals(mN)) {
        ++mRemaining;
      }
      // A prime p and its triple both map to 2p.
      if (mN.isEven() && mN.divide2().isProbablePrime()) {
        mRemaining += 2;
      }
    }
    --mRemaining;
    return mN;
  }
}
