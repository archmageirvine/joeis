package irvine.oeis.a331;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.a089.A089625;

/**
 * A331835 Replace 2^k in binary expansion of n with k-th prime number for any k &gt; 0 (and keep 2^0).
 * @author Gregory Morse
 */
public class A331835 extends Sequence0 {

  private final A089625 mSource = new A089625();
  private Z mA = Z.ZERO;
  private long mN = -1;

  @Override
  public Z next() {
    if ((++mN & 1) != 0) {
      return mA.add(1);
    }
    if (mN > 0) {
      mA = mSource.next();
    }
    return mA;
  }
}
