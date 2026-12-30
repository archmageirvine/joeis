package irvine.oeis.prime;

import java.util.ArrayList;
import java.util.List;
import java.util.function.LongBinaryOperator;

import irvine.factor.prime.Fast;
import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;

/**
 * Count primes of the form f(p, q) for the current prime p and primes q less than p.
 * @author Gregory Morse
 */
public class PrimePairCountSequence extends AbstractSequence {

  private final LongBinaryOperator mFunction;
  private final List<Long> mPrimes = new ArrayList<>();
  private final Fast mPrime = new Fast();
  private long mP = 1;

  /**
   * Construct the sequence.
   * @param offset sequence offset
   * @param function expression in p and q
   */
  public PrimePairCountSequence(final int offset, final LongBinaryOperator function) {
    super(offset);
    mFunction = function;
  }

  @Override
  public Z next() {
    mP = mPrime.nextPrime(mP);
    long count = 0;
    for (final long q : mPrimes) {
      if (mPrime.isPrime(mFunction.applyAsLong(mP, q))) {
        ++count;
      }
    }
    mPrimes.add(mP);
    return Z.valueOf(count);
  }
}
