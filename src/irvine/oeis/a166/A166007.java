package irvine.oeis.a166;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a000.A000040;

/**
 * A166007 Number of ones in the binary representation of the middle member q of the prime triple (p,q,r) with p&lt;q&lt;r=p+6.
 * @author Gregory Morse
 */
public class A166007 extends Sequence1 {

  private final A000040 mPrimes = new A000040();
  private Z mQ = mPrimes.next();
  private Z mR = mPrimes.next();

  @Override
  public Z next() {
    while (true) {
      final Z p = mQ;
      mQ = mR;
      mR = mPrimes.next();
      if (mR.subtract(p).equals(Z.SIX)) {
        return Z.valueOf(mQ.bitCount());
      }
    }
  }
}
