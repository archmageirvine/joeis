package irvine.oeis;

import java.util.function.LongPredicate;

import irvine.math.z.Z;
import irvine.oeis.a000.A000040;

/**
 * Filters primes by the difference of two residue-class prime counts.
 * @author Gregory Morse
 */
public class PrimeResidueRace extends Sequence1 {

  private final Sequence mPrimes = new A000040();
  private final int[] mWeights;
  private final LongPredicate mCondition;
  private long mDifference = 0;

  /**
   * Set up a prime race.
   * @param modulus common modulus of the residue classes
   * @param first residues counted positively
   * @param second residues counted negatively
   * @param condition predicate on the difference after counting the prime
   */
  protected PrimeResidueRace(final int modulus, final int[] first, final int[] second, final LongPredicate condition) {
    mWeights = new int[modulus];
    for (final int r : first) {
      ++mWeights[r];
    }
    for (final int r : second) {
      --mWeights[r];
    }
    mCondition = condition;
  }

  @Override
  public Z next() {
    while (true) {
      final Z p = mPrimes.next();
      mDifference += mWeights[(int) p.mod(mWeights.length)];
      if (mCondition.test(mDifference)) {
        return p;
      }
    }
  }
}
