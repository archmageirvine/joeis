package irvine.oeis.a344;

import java.util.TreeSet;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a228.A228139;

/**
 * A344477 Primes that occur as p - (digit product of p) for p in A228139.
 * @author Gregory Morse
 */
public class A344477 extends Sequence1 {

  private final TreeSet<Z> mPending = new TreeSet<>();
  private final A228139 mSeq = new A228139();
  private Z mScale = Z.ONE;
  private Z mMaxProduct = Z.ONE;
  private Z mBound = Z.ZERO;

  @Override
  public Z next() {
    while (mPending.isEmpty() || mPending.first().compareTo(mBound) >= 0) {
      final Z p = mSeq.next();
      while (p.compareTo(mScale.multiply(10)) >= 0) {
        mScale = mScale.multiply(10);
        mMaxProduct = mMaxProduct.multiply(9);
      }
      // With leading digit d and k further digits, p - product >= d(10^k - 9^k).
      // This lower bound never decreases, even when the digit count changes.
      mBound = mScale.subtract(mMaxProduct).multiply(p.divide(mScale));
      mPending.add(p.subtract(Functions.DIGIT_PRODUCT.z(p)));
    }
    return mPending.pollFirst();
  }
}
