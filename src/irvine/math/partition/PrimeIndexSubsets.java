package irvine.math.partition;

import java.util.HashSet;
import java.util.Set;
import java.util.function.BiConsumer;
import java.util.function.BinaryOperator;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;

/**
 * Submultiset statistics of the integer partition encoded by a Heinz number.
 * @author Gregory Morse
 */
public final class PrimeIndexSubsets {

  /** Statistic of the distinct submultisets. */
  public enum Statistic {
    /** Sums, including zero for the empty submultiset. */
    SUM,
    /** Products, including one for the empty submultiset. */
    PRODUCT,
    /** Averages of nonempty submultisets. */
    AVERAGE,
    /** Integer averages of nonempty submultisets. */
    INTEGER_AVERAGE,
    /** Greatest common divisors of nonempty submultisets. */
    GCD,
    /** Least common multiples of nonempty submultisets. */
    LCM
  }

  private final int[] mMultiplicity;
  private final Z[] mPart;
  private final Z mWeight;
  private final Z mSubmultisets;
  private Set<Z> mSums;

  /**
   * Recover the part sizes and multiplicities from the Heinz number.
   * @param n Heinz number
   */
  public PrimeIndexSubsets(final Z n) {
    final FactorSequence fs = Jaguar.factor(n);
    final Z[] primes = fs.toZArray();
    mPart = new Z[primes.length];
    mMultiplicity = new int[primes.length];
    Z total = Z.ZERO;
    Z choices = Z.ONE;
    for (int j = 0; j < primes.length; ++j) {
      mPart[j] = Functions.PRIME_PI.z(primes[j]);
      mMultiplicity[j] = fs.getExponent(primes[j]);
      total = total.add(mPart[j].multiply(mMultiplicity[j]));
      choices = choices.multiply(mMultiplicity[j] + 1L);
    }
    mWeight = total;
    mSubmultisets = choices;
  }

  /**
   * Return the integer partition's weight.
   * @return the sum of all parts
   */
  public Z weight() {
    return mWeight;
  }

  /**
   * Return the number of distinct submultisets, including the empty one.
   * @return the number
   */
  public Z submultisets() {
    return mSubmultisets;
  }

  /**
   * Test whether every part size occurs only once.
   * @return true for a strict partition
   */
  public boolean strict() {
    for (final int e : mMultiplicity) {
      if (e > 1) {
        return false;
      }
    }
    return true;
  }

  private void visit(final int k, final Z value, final int size, final BinaryOperator<Z> combine, final BiConsumer<Z, Integer> use) {
    if (k == mPart.length) {
      use.accept(value, size);
      return;
    }
    // Choose a multiplicity rather than a labelled subset of copies.
    visit(k + 1, value, size, combine, use);
    Z next = value;
    for (int j = 1; j <= mMultiplicity[k]; ++j) {
      next = combine.apply(next, mPart[k]);
      visit(k + 1, next, size + j, combine, use);
    }
  }

  private Set<Z> sums() {
    if (mSums == null) {
      mSums = new HashSet<>();
      visit(0, Z.ZERO, 0, Z::add, (value, size) -> mSums.add(value));
    }
    return mSums;
  }

  /**
   * Count distinct values of one statistic.
   * @param statistic statistic to compute
   * @return the count
   */
  public Z count(final Statistic statistic) {
    if (statistic == Statistic.SUM) {
      return Z.valueOf(sums().size());
    }
    if (statistic == Statistic.AVERAGE || statistic == Statistic.INTEGER_AVERAGE) {
      final Set<Q> averages = new HashSet<>();
      visit(0, Z.ZERO, 0, Z::add, (value, size) -> {
        if (size > 0) {
          final Q mean = new Q(value, size);
          if (statistic == Statistic.AVERAGE || mean.isInteger()) {
            averages.add(mean);
          }
        }
      });
      return Z.valueOf(averages.size());
    }
    final Set<Z> values = new HashSet<>();
    final boolean product = statistic == Statistic.PRODUCT;
    final Z identity = statistic == Statistic.GCD ? Z.ZERO : Z.ONE;
    final BinaryOperator<Z> combine = product ? Z::multiply : statistic == Statistic.GCD ? Z::gcd : Z::lcm;
    visit(0, identity, 0, combine, (value, size) -> {
      if (product || size > 0) {
        values.add(value);
      }
    });
    return Z.valueOf(values.size());
  }

  /**
   * Test whether no two distinct non-singleton submultisets have equal sums.
   * @return true if the sums are distinct
   */
  public boolean uniqueNonsingletonSums() {
    final Set<Z> sums = new HashSet<>();
    final boolean[] unique = {true};
    visit(0, Z.ZERO, 0, Z::add, (value, size) -> {
      if (size > 1 && !sums.add(value)) {
        unique[0] = false;
      }
    });
    return unique[0];
  }

  /**
   * Find the least positive missing sum, or zero when all weights are reached.
   * @return least missing sum up to the total weight
   */
  public Z leastMissing() {
    Z covered = Z.ZERO;
    for (int j = 0; j < mPart.length; ++j) {
      final Z next = covered.add(1);
      if (mPart[j].compareTo(next) > 0) {
        return next;
      }
      covered = covered.add(mPart[j].multiply(mMultiplicity[j]));
    }
    return Z.ZERO;
  }

  /**
   * Find the greatest missing sum up to the total weight.
   * @return greatest missing sum, or zero when there is none
   */
  public Z greatestMissing() {
    // Complementing a submultiset reflects the set of sums about half the weight.
    final Z least = leastMissing();
    return least.isZero() ? Z.ZERO : mWeight.subtract(least);
  }
}
