package irvine.oeis.a112;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A112231 Repeat each prime in the sequence of natural numbers.
 * @author Gregory Morse
 */
public class A112231 extends Sequence1 {

  private final boolean mPrime;
  private Z mN = Z.ZERO;
  private boolean mRepeat;

  protected A112231(final boolean prime) {
    mPrime = prime;
  }

  /** Construct the sequence. */
  public A112231() {
    this(true);
  }

  @Override
  public Z next() {
    if (mRepeat) {
      mRepeat = false;
    } else {
      mN = mN.add(1);
      mRepeat = !mN.isOne() && mN.isPrime() == mPrime;
    }
    return mN;
  }
}
