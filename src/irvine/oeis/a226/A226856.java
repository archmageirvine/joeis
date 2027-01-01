package irvine.oeis.a226;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a000.A000040;

/**
 * A226856 Numbers A226770((prime(n))^2-1).
 * @author Gregory Morse
 */
public class A226856 extends Sequence1 {

  private final A000040 mPrimes = new A000040();
  private final A226770 mSeq = new A226770();

  @Override
  public Z next() {
    return mSeq.a(mPrimes.next().square().subtract(1));
  }
}
