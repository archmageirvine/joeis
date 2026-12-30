package irvine.oeis.a329;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a025.A025487;
import irvine.oeis.a064.A064989;

/**
 * A329899 If A181815(n) is odd, a(n) = A064989(A025487(n)), otherwise a(n) = A025487(n)/2.
 * @author Gregory Morse
 */
public class A329899 extends Sequence1 {

  private final A025487 mSeq = new A025487();
  private final A064989 mShift = new A064989();

  @Override
  public Z next() {
    final Z k = mSeq.next();
    return A329897.isEqual(k) ? mShift.a(k) : k.divide2();
  }
}
