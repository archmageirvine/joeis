package irvine.oeis.transform;

import java.util.PriorityQueue;

import irvine.factor.prime.Fast;
import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;
import irvine.oeis.Sequence;
import irvine.oeis.memory.MemorySequence;

/**
 * Lists integers whose prime exponents belong to a prescribed increasing sequence.
 * @author Gregory Morse
 */
public class RestrictedPrimeExponentSequence extends AbstractSequence {
  private final Fast mPrime = new Fast();
  private final PriorityQueue<Term> mQueue = new PriorityQueue<>();
  private final MemorySequence mExponents;

  private static final class Term implements Comparable<Term> {
    private final Z mPrefix;
    private final Z mLastPrime;
    private final int mExponent;
    private final Z mValue;

    private Term(final Z prefix, final Z lastPrime, final int exponent, final long power) {
      mPrefix = prefix;
      mLastPrime = lastPrime;
      mExponent = exponent;
      mValue = prefix.multiply(lastPrime.pow(power));
    }

    @Override
    public int compareTo(final Term other) {
      return mValue.compareTo(other.mValue);
    }
  }

  /**
   * Construct the sequence, including 1.
   * @param offset sequence offset
   * @param exponents infinite strictly increasing sequence of positive exponents
   */
  public RestrictedPrimeExponentSequence(final int offset, final Sequence exponents) {
    super(offset);
    mExponents = MemorySequence.cachedSequence(exponents);
  }

  private void offer(final Z prefix, final Z prime, final int index) {
    mQueue.add(new Term(prefix, prime, index, mExponents.a(index).longValueExact()));
  }

  @Override
  public Z next() {
    if (mQueue.isEmpty()) {
      offer(Z.ONE, Z.TWO, 0);
      return Z.ONE;
    }
    final Term term = mQueue.remove();
    final Z nextPrime = mPrime.nextPrime(term.mLastPrime);
    // A higher exponent has just one predecessor. At the smallest
    // exponent only, also advance to the next prime at the same prefix.
    offer(term.mPrefix, term.mLastPrime, term.mExponent + 1);
    if (term.mExponent == 0) {
      offer(term.mPrefix, nextPrime, 0);
    }
    // The first child of a prefix introduces its smallest new prime.
    offer(term.mValue, nextPrime, 0);
    return term.mValue;
  }
}
