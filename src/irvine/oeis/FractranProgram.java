package irvine.oeis;

import java.util.Arrays;
import java.util.TreeSet;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.q.Q;
import irvine.math.z.Z;

/**
 * An ordered list of FRACTRAN fractions.
 * @author Gregory Morse
 */
public final class FractranProgram {

  private final Q[] mRules;

  /**
   * Construct the program from fractions in rule order.
   * @param rules positive fractions
   */
  public FractranProgram(final Q... rules) {
    mRules = rules.clone();
  }

  /**
   * Construct a program from two finite sequences of coefficients.
   * @param numerators numerators
   * @param denominators denominators
   * @param length number of fractions
   */
  public FractranProgram(final Sequence numerators, final Sequence denominators, final int length) {
    mRules = new Q[length];
    for (int k = 0; k < length; ++k) {
      mRules[k] = new Q(numerators.next(), denominators.next());
    }
  }

  /**
   * Apply the first permitted fraction.
   * @param n input state
   * @return successor, or minus one if no rule applies
   */
  public Z step(final Z n) {
    for (final Q rule : mRules) {
      if (n.mod(rule.den()).isZero()) {
        return n.divide(rule.den()).multiply(rule.num());
      }
    }
    return Z.NEG_ONE;
  }

  private static long[] valuations(final Z n, final Z[] primes) {
    final FactorSequence fs = Jaguar.factor(n);
    return Arrays.stream(primes).mapToLong(fs::getExponent).toArray();
  }

  private static boolean applies(final long[] state, final long[] need) {
    for (int k = 0; k < state.length; ++k) {
      if (state[k] < need[k]) {
        return false;
      }
    }
    return true;
  }

  private static long repeat(final long[] state, final long[] need, final long[] change) {
    long limit = Long.MAX_VALUE;
    for (int k = 0; k < state.length; ++k) {
      if (change[k] < 0) {
        limit = Math.min(limit, (state[k] - need[k]) / -change[k] + 1);
      }
    }
    return limit;
  }

  private static long firstEnabled(final long[] state, final long[] need, final long[] change, final long limit) {
    long first = 1;
    long last = limit;
    for (int k = 0; k < state.length; ++k) {
      final long gap = need[k] - state[k];
      if (gap > 0) {
        if (change[k] <= 0) {
          return limit;
        }
        first = Math.max(first, 1 + (gap - 1) / change[k]);
      } else if (change[k] < 0) {
        last = Math.min(last, gap / change[k]);
      }
    }
    return first <= last ? first : limit;
  }

  private static long stopAtTarget(final long[] state, final long[] target, final long[] change, final long limit) {
    long result = 0;
    for (int k = 0; k < state.length; ++k) {
      final long difference = target[k] - state[k];
      if (change[k] == 0) {
        if (difference != 0) {
          return limit;
        }
      } else {
        final long at = difference / change[k];
        if (difference % change[k] != 0 || at <= 0 || at > limit || result != 0 && result != at) {
          return limit;
        }
        result = at;
      }
    }
    return result == 0 ? limit : result;
  }

  /**
   * Count steps to a specified reachable state in a prime-game run.
   * @param start positive initial state
   * @param end positive target reachable from the initial state
   * @return number of individual fraction applications
   */
  public Z stepsTo(final Z start, final Z end) {
    final TreeSet<Z> factorPrimes = new TreeSet<>();
    for (final Q r : mRules) {
      factorPrimes.addAll(Arrays.asList(Jaguar.factor(r.num()).toZArray()));
      factorPrimes.addAll(Arrays.asList(Jaguar.factor(r.den()).toZArray()));
    }
    factorPrimes.addAll(Arrays.asList(Jaguar.factor(start).toZArray()));
    factorPrimes.addAll(Arrays.asList(Jaguar.factor(end).toZArray()));
    final Z[] primes = factorPrimes.toArray(new Z[0]);
    final long[] state = valuations(start, primes);
    final long[] target = valuations(end, primes);
    final long[][] need = new long[mRules.length][];
    final long[][] changes = new long[mRules.length][];
    for (int i = 0; i < mRules.length; ++i) {
      need[i] = valuations(mRules[i].den(), primes);
      changes[i] = valuations(mRules[i].num(), primes);
      for (int k = 0; k < primes.length; ++k) {
        changes[i][k] -= need[i][k];
      }
    }
    Z steps = Z.ZERO;
    while (!Arrays.equals(state, target)) {
      int i = 0;
      while (i < need.length && !applies(state, need[i])) {
        ++i;
      }
      if (i == need.length) {
        throw new IllegalStateException("FRACTRAN halted before reaching its target");
      }
      final long[] change = changes[i];
      long run = repeat(state, need[i], change);
      // A repeated fraction stops as soon as it is disabled or an earlier
      // fraction is enabled. Both conditions are linear in the run length.
      for (int j = 0; j < i; ++j) {
        run = firstEnabled(state, need[j], change, run);
      }
      run = stopAtTarget(state, target, change, run);
      if (run == Long.MAX_VALUE) {
        throw new IllegalStateException("FRACTRAN target not reached in a repeating rule");
      }
      for (int k = 0; k < primes.length; ++k) {
        state[k] = Math.addExact(state[k], Math.multiplyExact(change[k], run));
      }
      steps = steps.add(run);
    }
    return steps;
  }
}
