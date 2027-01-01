package irvine.oeis.a318;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A318938 If n=0 then 1 otherwise 16*(1+22*A318935(n))*(sum of cubes of odd divisors of n).
 * @author Gregory Morse
 */
public class A318938 extends Sequence0 {

  private final A318935 mA = new A318935();
  private final long mFactor;
  private final long mScale;
  private long mN = -1;

  protected A318938(final long factor, final long scale) {
    mFactor = factor;
    mScale = scale;
  }

  /** Construct the sequence. */
  public A318938() {
    this(16, 22);
  }

  @Override
  public Z next() {
    if (++mN == 0) {
      return Z.ONE;
    }
    return mA.next().multiply(mScale).add(1).multiply(mFactor).multiply(Jaguar.factor(mN >> Long.numberOfTrailingZeros(mN)).sigma(3));
  }
}
