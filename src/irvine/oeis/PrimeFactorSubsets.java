package irvine.oeis;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;

/**
 * Subsets of the first n positive integers with distinct prime representatives.
 * @author Gregory Morse
 */
public class PrimeFactorSubsets extends Sequence0 {

  /** Conditions on the possible sets of representatives. */
  public enum Condition {
    /** Some choice exists. */
    ANY,
    /** No choice exists. */
    NONE,
    /** Exactly one set is obtainable. */
    UNIQUE,
    /** The subset is maximal. */
    MAXIMAL
  }

  private final Condition mCondition;
  private final boolean mIncludeLast;
  private int mN = -1;

  /**
   * Construct the sequence.
   * @param condition condition on the representatives
   * @param includeLast require the subset to contain n
   */
  public PrimeFactorSubsets(final Condition condition, final boolean includeLast) {
    mCondition = condition;
    mIncludeLast = includeLast;
  }

  private Set<Z> extend(final Set<Z> choices, final Z[] primes) {
    final Set<Z> res = new HashSet<>();
    for (final Z mask : choices) {
      for (final Z p : primes) {
        final int bit = p.intValueExact();
        if (!mask.testBit(bit)) {
          res.add(mask.setBit(bit));
        }
      }
    }
    return res;
  }

  @Override
  public Z next() {
    if (++mN == 0) {
      return mIncludeLast || mCondition == Condition.NONE ? Z.ZERO : Z.ONE;
    }
    // Group subsets by the entire collection of prime sets they can realize.
    Map<Set<Z>, Z> counts = new HashMap<>();
    counts.put(Set.of(Z.ZERO), Z.ONE);
    Z all = Z.ZERO;
    int free = 0;
    for (int k = 1; k <= mN; ++k) {
      final Z[] primes = Jaguar.factor(k).toZArray();
      final boolean required = mIncludeLast && k == mN;
      if (k > mN / 2 && primes.length == 1 && primes[0].intValueExact() == k) {
        // This prime occurs nowhere else. Maximal subsets must include it.
        if (!required && mCondition != Condition.MAXIMAL) {
          ++free;
        }
        continue;
      }
      for (final Z p : primes) {
        all = all.setBit(p.intValueExact());
      }
      final Map<Set<Z>, Z> next = required ? new HashMap<>() : new HashMap<>(counts);
      for (final Map.Entry<Set<Z>, Z> e : counts.entrySet()) {
        final Set<Z> choices = extend(e.getKey(), primes);
        if (!choices.isEmpty()) {
          next.merge(choices, e.getValue(), Z::add);
        }
      }
      counts = next;
    }
    if (mCondition == Condition.MAXIMAL) {
      // Any unused prime could itself be added to the subset.
      return counts.getOrDefault(Set.of(all), Z.ZERO);
    }
    Z sum = Z.ZERO;
    for (final Map.Entry<Set<Z>, Z> e : counts.entrySet()) {
      if (mCondition != Condition.UNIQUE || e.getKey().size() == 1) {
        sum = sum.add(e.getValue());
      }
    }
    sum = sum.shiftLeft(free);
    return mCondition == Condition.NONE ? Z.ONE.shiftLeft(mN - (mIncludeLast ? 1 : 0)).subtract(sum) : sum;
  }
}
