package irvine.oeis.a214;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a003.A003842;

/**
 * A214317 a(n) = length-n prefix of the Fibonacci word A003842.
 * @author Gregory Morse
 */
public class A214317 extends Sequence1 {

  private final A003842 mSeq = new A003842();
  private Z mPrefix = Z.ZERO;

  @Override
  public Z next() {
    mPrefix = mPrefix.multiply(10).add(mSeq.next());
    return mPrefix;
  }
}
