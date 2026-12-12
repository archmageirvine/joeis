package irvine.oeis.closure;

import java.util.Comparator;
import java.util.PriorityQueue;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;
import irvine.oeis.Sequence;
import irvine.oeis.memory.MemorySequence;

/**
 * Products of primes drawn from a strictly increasing stream of primes.
 * @author Gregory Morse
 */
public class PrimeMultiplicativeClosureSequence extends AbstractSequence {
  private static final class State {
    private final Z mValue;
    private final int mIndex;

    private State(final Z value, final int index) {
      mValue = value;
      mIndex = index;
    }
  }

  private final MemorySequence mPrimes;
  private final PriorityQueue<State> mQueue = new PriorityQueue<>(Comparator.comparing(s -> s.mValue));

  /**
   * Construct the multiplicative closure of a prime stream.
   * @param offset sequence offset
   * @param primes increasing sequence of distinct primes
   */
  public PrimeMultiplicativeClosureSequence(final int offset, final Sequence primes) {
    super(offset);
    mPrimes = MemorySequence.cachedSequence(primes);
    mQueue.add(new State(Z.ONE, -1));
  }

  @Override
  public Z next() {
    final State s = mQueue.poll();
    if (s == null) {
      return null;
    }
    final int i = s.mIndex;
    final Z next = mPrimes.a(i + 1);
    if (i < 0) {
      if (next != null) {
        mQueue.add(new State(next, 0));
      }
    } else {
      // The parent either removes a repeated largest prime or decreases
      // a unique largest prime by one position in the source stream.
      final Z p = mPrimes.a(i);
      mQueue.add(new State(s.mValue.multiply(p), i));
      if (next != null) {
        mQueue.add(new State(s.mValue.divide(p).multiply(next), i + 1));
      }
    }
    return s.mValue;
  }
}
