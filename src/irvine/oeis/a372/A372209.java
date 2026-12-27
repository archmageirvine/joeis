package irvine.oeis.a372;

import irvine.math.z.Z;
import irvine.oeis.prime.ConsecutiveSequence;

/**
 * A372209 Primes p_1 where products m of k = 3 consecutive primes p_1..p_k are such that only p_1 &lt; m^(1/k).
 * @author Gregory Morse
 */
public class A372209 extends ConsecutiveSequence {

  private final int mLength;
  private final boolean mProduct;

  protected A372209(final int length, final boolean product) {
    super(1, 1, 8);
    mLength = length;
    mProduct = product;
  }

  /** Construct the sequence. */
  public A372209() {
    this(3, false);
  }

  @Override
  public Z next() {
    while (true) {
      advance();
      final Z second = mTerms[(mCix + 1) & mMask];
      // Cancel the second prime from both sides of the comparison.
      Z m = mTerms[mCix];
      for (int k = 2; k < mLength; ++k) {
        m = m.multiply(mTerms[(mCix + k) & mMask]);
      }
      if (m.compareTo(second.pow(mLength - 1)) < 0) {
        return mProduct ? m.multiply(second) : mTerms[mCix];
      }
    }
  }
}
