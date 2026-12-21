package irvine.oeis.a325;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a181.A181819;

/**
 * A325277 Irregular triangle read by rows where row 1 is {1} and row n is the sequence starting with n and repeatedly applying A181819 until a prime number is reached.
 * @author Gregory Morse
 */
public class A325277 extends Sequence1 {

  private final A181819 mShadow = new A181819();
  private long mN;
  private Z mTerm = Z.ONE;

  @Override
  public Z next() {
    mTerm = mTerm.isOne() || mTerm.isProbablePrime() ? Z.valueOf(++mN) : mShadow.a(mTerm);
    return mTerm;
  }
}
