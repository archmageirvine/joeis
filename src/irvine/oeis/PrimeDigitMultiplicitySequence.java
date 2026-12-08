package irvine.oeis;

import java.util.PriorityQueue;

import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.math.z.ZUtils;

/**
 * Products of powers of two distinct primes in which every decimal
 * digit occurs a prime number of times.
 * @author Gregory Morse
 */
public class PrimeDigitMultiplicitySequence extends Sequence1 {

  private static final Z MINIMUM = Z.TEN.pow(19);

  private final int mP;
  private final int mQ;
  private final PriorityQueue<Z> mQueue = new PriorityQueue<>();
  private Z mRowStart;

  /**
   * Construct a sequence for the two specified primes.
   * @param p first prime
   * @param q second prime
   */
  protected PrimeDigitMultiplicitySequence(final int p, final int q) {
    this(p, q, false);
  }

  /**
   * Construct a sequence for the two specified primes.
   * @param p first prime
   * @param q second prime
   * @param positiveExponents whether both exponents must be positive
   */
  protected PrimeDigitMultiplicitySequence(final int p, final int q, final boolean positiveExponents) {
    mP = p;
    mQ = q;
    mRowStart = positiveExponents ? Z.valueOf((long) p * q) : Z.ONE;
    mQueue.add(mRowStart);
  }

  private static boolean accepts(final Z n) {
    if (n.compareTo(MINIMUM) < 0) {
      return false;
    }
    for (final int count : ZUtils.digitCounts(n)) {
      if (!Predicates.PRIME.is(count)) {
        return false;
      }
    }
    return true;
  }

  @Override
  public Z next() {
    while (true) {
      final Z value = mQueue.remove();
      // Merge the rows of successive p-multiples for each exponent of q.
      // A new row cannot contribute until its first term is reached.
      if (value.equals(mRowStart)) {
        mRowStart = mRowStart.multiply(mQ);
        mQueue.add(mRowStart);
      }
      mQueue.add(value.multiply(mP));
      if (accepts(value)) {
        return value;
      }
    }
  }
}
