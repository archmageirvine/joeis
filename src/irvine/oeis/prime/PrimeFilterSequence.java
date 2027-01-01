package irvine.oeis.prime;

import java.util.function.BiPredicate;
import java.util.function.Predicate;

import irvine.math.z.Z;
import irvine.oeis.AbstractSequence;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * Filter the primes, deferring initialization of the prime sieve until the first term.
 * @author Gregory Morse
 */
public class PrimeFilterSequence extends AbstractSequence {

  private final BiPredicate<Integer, Z> mTest;
  private FilterSequence mFilter;

  /**
   * Construct the sequence.
   * @param offset first index
   * @param test predicate on the one-based prime index and the prime
   */
  public PrimeFilterSequence(final int offset, final BiPredicate<Integer, Z> test) {
    super(offset);
    mTest = test;
  }

  /**
   * Construct the sequence.
   * @param offset first index
   * @param test predicate on the prime
   */
  public PrimeFilterSequence(final int offset, final Predicate<Z> test) {
    this(offset, (k, p) -> test.test(p));
  }

  @Override
  public Z next() {
    if (mFilter == null) {
      mFilter = new FilterSequence(getOffset(), new A000040(), 1, mTest);
    }
    return mFilter.next();
  }
}
