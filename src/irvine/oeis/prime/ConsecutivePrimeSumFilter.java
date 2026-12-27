package irvine.oeis.prime;

import java.util.function.Function;

import irvine.factor.prime.Fast;
import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.Sequence1;

/**
 * Filter terms whose image is a sum of a fixed number of consecutive primes.
 * @author Gregory Morse
 */
public class ConsecutivePrimeSumFilter extends Sequence1 {

  private final Fast mPrime = new Fast();
  private final Sequence mSource;
  private final Function<Z, Z> mTarget;
  private final Z[] mWindow;
  private final Z mFirst;

  /**
   * Construct the sequence.
   * @param source candidate terms
   * @param width number of consecutive primes
   * @param target sum to test for each candidate
   */
  protected ConsecutivePrimeSumFilter(final Sequence source, final int width, final Function<Z, Z> target) {
    if (width < 2) {
      throw new IllegalArgumentException();
    }
    mSource = source;
    mTarget = target;
    mWindow = new Z[width];
    Z sum = Z.ZERO;
    Z p = Z.ONE;
    for (int k = 0; k < width; ++k) {
      p = mPrime.nextPrime(p);
      sum = sum.add(p);
    }
    mFirst = sum;
  }

  private boolean matches(final Z target) {
    if (target.isEven() == mFirst.isEven()) {
      return target.equals(mFirst);
    }
    if (target.compareTo(mFirst) < 0) {
      return false;
    }
    // Start with the largest prime at most the mean and its successor.
    final Z mean = target.divide(mWindow.length);
    Z lo = mPrime.prevPrime(mean.add(1));
    Z hi = mPrime.nextPrime(mean);
    Z sum = lo.add(hi);
    for (int k = 2; k < mWindow.length; ++k) {
      mWindow[k] = hi;
      hi = mPrime.nextPrime(hi);
      sum = sum.add(hi);
    }
    // Slide left. Stop before losing the prime strictly above the mean.
    for (int k = mWindow.length - 1; k >= 2 && sum.compareTo(target) > 0; --k) {
      if (lo.equals(Z.TWO)) {
        return false;
      }
      lo = mPrime.prevPrime(lo);
      sum = sum.subtract(hi).add(lo);
      hi = mWindow[k];
    }
    return sum.equals(target);
  }

  @Override
  public Z next() {
    Z t;
    while ((t = mSource.next()) != null && !matches(mTarget.apply(t))) {
      // Continue.
    }
    return t;
  }
}
