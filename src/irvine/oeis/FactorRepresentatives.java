package irvine.oeis;

import java.util.HashSet;
import java.util.Set;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;

/**
 * Unordered factorizations classified by sets of distinct representatives of their factors.
 * @author Gregory Morse
 */
public class FactorRepresentatives extends Sequence1 {

  /** Conditions on the sets of representatives. */
  public enum Condition {
    /** No choice exists. */
    NONE,
    /** At least one choice exists. */
    ANY,
    /** All choices yield the same set. */
    UNIQUE
  }

  private final boolean mPrime;
  private final Condition mCondition;
  private int mN = 0;

  /**
   * Construct the sequence.
   * @param prime select prime divisors only, rather than arbitrary divisors
   * @param condition condition on sets of representatives
   */
  public FactorRepresentatives(final boolean prime, final Condition condition) {
    mPrime = prime;
    mCondition = condition;
  }

  private Z count(final int n, final int least, final Set<Z> sets) {
    if (n == 1) {
      final boolean accept = mCondition == Condition.UNIQUE ? sets.size() == 1 : sets.isEmpty() == (mCondition == Condition.NONE);
      return accept ? Z.ONE : Z.ZERO;
    }
    Z sum = Z.ZERO;
    for (final Z d : Jaguar.factor(n).divisors()) {
      final int k = d.intValueExact();
      if (k >= least && (k == n || k <= n / k)) {
        final Set<Z> next = new HashSet<>();
        final Z[] choices = mPrime ? Jaguar.factor(k).toZArray() : Jaguar.factor(k).divisors();
        // Different assignments with the same image have identical continuations.
        for (final Z choice : choices) {
          final int bit = choice.intValueExact();
          for (final Z set : sets) {
            if (!set.testBit(bit)) {
              next.add(set.setBit(bit));
            }
          }
        }
        if (!next.isEmpty() || mCondition == Condition.NONE) {
          sum = sum.add(count(n / k, k, next));
        }
      }
    }
    return sum;
  }

  @Override
  public Z next() {
    return count(++mN, 2, Set.of(Z.ZERO));
  }
}
