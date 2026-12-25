package irvine.oeis.prime;

import irvine.factor.prime.Fast;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * Filters consecutive-prime windows by primality of a sum of powers or a related value.
 * @author Gregory Morse
 */
public class ConsecutivePrimePowerFilter extends Sequence1 {

  /** Condition imposed on the window. */
  protected enum Mode {
    /** The shifted sum is prime. */
    PRIME,
    /** The sum is two away from a prime in both directions. */
    TWIN,
    /** The three- and five-term sums starting at the first prime are prime. */
    THREE_AND_FIVE,
    /** The arithmetic mean is an integer prime. */
    AVERAGE
  }

  private final Fast mPrime = new Fast();
  private final Z[] mWindow;
  private final int mPower;
  private final int mShift;
  private final int mResult;
  private final Mode mMode;
  private Z mSum = Z.ZERO;
  private long mIndex = 1;
  private int mHead = 0;

  /**
   * Construct the sequence.
   * @param width number of consecutive primes
   * @param power power of each prime in the sum
   * @param shift additive shift of the sum
   * @param result zero for the sum, positive for a prime's position, negative for the starting index
   * @param mode window condition
   */
  protected ConsecutivePrimePowerFilter(final int width, final int power, final int shift, final int result, final Mode mode) {
    mWindow = new Z[width];
    mPower = power;
    mShift = shift;
    mResult = result;
    mMode = mode;
    Z p = Z.ONE;
    for (int j = 0; j < width; ++j) {
      p = mPrime.nextPrime(p);
      mWindow[j] = p;
      mSum = mSum.add(p.pow(power));
    }
  }

  private Z at(final int j) {
    return mWindow[(mHead + j) % mWindow.length];
  }

  private boolean accept(final Z value) {
    switch (mMode) {
      case PRIME:
        return mPrime.isPrime(value);
      case TWIN:
        return mPrime.isPrime(value.subtract(2)) && mPrime.isPrime(value.add(2));
      case THREE_AND_FIVE:
        return mPrime.isPrime(value) && mPrime.isPrime(at(0).add(at(1)).add(at(2)));
      case AVERAGE:
        return value.mod(mWindow.length) == 0 && mPrime.isPrime(value.divide(mWindow.length));
      default:
        throw new IllegalStateException();
    }
  }

  @Override
  public Z next() {
    while (true) {
      final Z value = mSum.add(mShift);
      final boolean accept = accept(value);
      final Z result = !accept ? null : mResult == 0 ? value : mResult < 0 ? Z.valueOf(mIndex) : at(mResult - 1);
      final Z p = mPrime.nextPrime(at(mWindow.length - 1));
      mSum = mSum.subtract(mWindow[mHead].pow(mPower)).add(p.pow(mPower));
      mWindow[mHead] = p;
      mHead = (mHead + 1) % mWindow.length;
      ++mIndex;
      if (result != null) {
        return result;
      }
    }
  }
}
