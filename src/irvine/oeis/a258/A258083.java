package irvine.oeis.a258;

import irvine.math.z.Z;
import irvine.oeis.recur.LeastUnusedMultipleSequence;

/**
 * A258083 Smallest multiple of 3 not appearing earlier that ends with n.
 * @author Gregory Morse
 */
public class A258083 extends LeastUnusedMultipleSequence {

  private final int mDivisor;
  private Z mN = Z.ZERO;
  private Z mPower = Z.TEN;

  protected A258083(final int divisor) {
    super(0);
    mDivisor = divisor;
  }

  /** Construct the sequence. */
  public A258083() {
    this(3);
  }

  @Override
  protected Z select(final Z h, final Z i, final Z j) {
    mN = mN.add(1);
    if (mN.equals(mPower)) {
      mPower = mPower.multiply(10);
    }
    Z t = mN;
    while (t.mod(mDivisor) != 0 || used(t)) {
      t = t.add(mPower);
    }
    return t;
  }
}
