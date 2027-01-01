package irvine.oeis.a095;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A095252 a(n) = floor(sqrt{concatenation n,(n-1),...,3,2,1}).
 * @author Gregory Morse
 */
public class A095252 extends Sequence1 {

  private long mN = 0;
  private Z mValue = Z.ZERO;
  private Z mScale = Z.ONE;

  @Override
  public Z next() {
    mValue = mValue.add(mScale.multiply(++mN));
    mScale = mScale.multiply(Z.TEN.pow(Long.toString(mN).length()));
    return mValue.sqrt();
  }
}
