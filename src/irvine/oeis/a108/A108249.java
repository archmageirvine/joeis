package irvine.oeis.a108;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;

/**
 * A108249 Consider primes p and q such that p = 3^k + 20 and q = 3^(k+1) + 20 for some k; sequence gives values of p.
 * @author Gregory Morse
 */
public class A108249 extends AbstractSequence {

  private final int mBase;
  private final int mShift;
  private final boolean mSecond;
  private Z mPower = Z.ONE;

  /** Construct the sequence. */
  public A108249() {
    this(1, 3, 20, false);
  }

  /**
   * Prime pairs from consecutive shifted powers.
   * @param offset first index
   * @param base power base
   * @param shift additive constant
   * @param second return the second prime of each pair
   */
  protected A108249(final int offset, final int base, final int shift, final boolean second) {
    super(offset);
    mBase = base;
    mShift = shift;
    mSecond = second;
  }

  @Override
  public Z next() {
    while (true) {
      final Z p = mPower.add(mShift);
      mPower = mPower.multiply(mBase);
      if (p.isProbablePrime()) {
        final Z q = mPower.add(mShift);
        if (q.isProbablePrime()) {
          return mSecond ? q : p;
        }
      }
    }
  }
}
