package irvine.oeis.a304;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a303.A303500;

/**
 * A304023 a(n) is the smallest integer with n digits in base 3/2 expressed in base 3/2.
 * @author Gregory Morse
 */
public class A304023 extends Sequence1 {

  private final A303500 mSeq = new A303500();
  private boolean mFirst = true;

  @Override
  public Z next() {
    if (mFirst) {
      mFirst = false;
      return Z.ZERO;
    }
    return mSeq.next().multiply(10);
  }
}
