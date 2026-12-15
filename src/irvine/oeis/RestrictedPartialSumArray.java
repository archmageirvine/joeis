package irvine.oeis;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import irvine.factor.prime.Fast;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaArray;

/**
 * Words over a positive integer alphabet with restrictions on partial sums.
 * @author Gregory Morse
 */
public class RestrictedPartialSumArray extends AbstractSequence {

  /** Conditions on the partial sums. */
  public enum Rule {
    /** Each prefix sum is divisible by one of the specified divisors. */
    DIVISIBLE,
    /** No prefix sum is prime. */
    NONPRIME,
    /** Neither prefix nor suffix sums are prime. */
    BOTH
  }

  private final Fast mPrime = new Fast();
  private final Rule mRule;
  private final boolean mDistinct;
  private final int[] mDivisors;
  /** Select a fixed length, fixed alphabet, diagonal or the whole array. */
  protected enum Mode {
    LENGTH, ALPHABET, DIAGONAL, ARRAY
  }

  private final Sequence mSeq;
  private final List<Z> mPairs = new ArrayList<>(List.of(Z.ZERO));

  /**
   * Construct the array.
   * @param mode choice of indices
   * @param size fixed length or alphabet size, ignored for the array and diagonal
   * @param rule partial sum condition
   * @param distinct require adjacent letters to differ
   * @param divisors permitted divisors for the divisibility condition
   */
  protected RestrictedPartialSumArray(final Mode mode, final int size, final Rule rule, final boolean distinct, final int... divisors) {
    super(1);
    mRule = rule;
    mDistinct = distinct;
    mDivisors = divisors;
    final int shift = rule == Rule.DIVISIBLE ? 1 : 2;
    if (mode == Mode.LENGTH) {
      mSeq = new LambdaSequence(1, k -> count(size, Math.toIntExact(k + shift), null));
    } else if (mode == Mode.ALPHABET) {
      final Walk walk = new Walk(size);
      mSeq = new LambdaSequence(1, n -> count(Math.toIntExact(n), size, walk));
    } else if (mode == Mode.DIAGONAL) {
      mSeq = new LambdaSequence(1, n -> count(Math.toIntExact(n), Math.toIntExact(n + shift), null));
    } else {
      final Map<Integer, Walk> columns = new HashMap<>();
      mSeq = new LambdaArray(1, 1, 1, -1, (n, k) -> count(n, k + shift, columns.computeIfAbsent(k + shift, Walk::new)));
    }
  }

  private boolean allowed(final int s) {
    if (mRule == Rule.DIVISIBLE) {
      for (final int d : mDivisors) {
        if (s % d == 0) {
          return true;
        }
      }
      return false;
    }
    return !mPrime.isPrime(s);
  }

  private Z pairs(final int max) {
    while (mPairs.size() <= max) {
      final int k = mPairs.size();
      long count = 0;
      if (allowed(k)) {
        for (int j = 1; j < k; ++j) {
          if (allowed(j) && allowed(j + k)) {
            count += 2;
          }
        }
        if (!mDistinct && allowed(2 * k)) {
          ++count;
        }
      }
      mPairs.add(mPairs.get(k - 1).add(count));
    }
    return mPairs.get(max);
  }

  private final class Walk {
    private final int mMax;
    private final List<Z> mTotals = new ArrayList<>(List.of(Z.ONE));
    private Z[] mWays = {Z.ONE};
    private Z[][] mLast = new Z[1][];

    private Walk(final int max) {
      mMax = max;
    }

    private Z get(final int s) {
      return s < 0 || s >= mWays.length || mWays[s] == null ? Z.ZERO : mWays[s];
    }

    private void step(final int low, final int high, final int total, final boolean[] ok) {
      final Z[] next = new Z[high + 1];
      final Z[][] last = mDistinct ? new Z[high + 1][] : null;
      Z sum = Z.ZERO;
      Z window = Z.ZERO;
      for (int s = low; s <= high; ++s) {
        if (!mDistinct) {
          // The last letter can be any of 1..mMax.
          if (s == low) {
            for (int j = 1; j <= mMax; ++j) {
              window = window.add(get(s - j));
            }
          } else {
            window = window.add(get(s - 1)).subtract(get(s - mMax - 1));
          }
        }
        if (ok[s] && (total == 0 || ok[total - s])) {
          if (mDistinct) {
            window = Z.ZERO;
            last[s] = new Z[mMax + 1];
            for (int j = Math.max(1, s - mWays.length + 1); j <= Math.min(mMax, s); ++j) {
              final Z[] prev = mLast[s - j];
              final Z v = prev == null || prev[j] == null ? get(s - j) : get(s - j).subtract(prev[j]);
              last[s][j] = v;
              window = window.add(v);
            }
          }
          next[s] = window;
          sum = sum.add(window);
        }
      }
      mWays = next;
      mLast = last;
      mTotals.add(sum);
    }

    private Z count(final int n, final int total, final boolean[] ok) {
      while (mTotals.size() <= n) {
        final int k = mTotals.size();
        // For fixed total, a prefix s leaves a suffix total-s consisting
        // of exactly n-k letters, each between 1 and mMax.
        final int low = total == 0 ? k : Math.max(k, total - (n - k) * mMax);
        final int high = total == 0 ? k * mMax : Math.min(k * mMax, total - (n - k));
        step(low, high, total, ok);
      }
      return mTotals.get(n);
    }
  }

  private Z count(final int n, final int max, final Walk walk) {
    if (mRule == Rule.BOTH && n == 2) {
      return pairs(max);
    }
    final boolean[] ok = new boolean[n * max + 1];
    ok[0] = true;
    for (int s = 1; s < ok.length; ++s) {
      ok[s] = allowed(s);
    }
    if (mRule != Rule.BOTH) {
      return (walk == null ? new Walk(max) : walk).count(n, 0, ok);
    }
    Z sum = Z.ZERO;
    for (int t = n; t < ok.length; ++t) {
      if (ok[t]) {
        sum = sum.add(new Walk(max).count(n, t, ok));
      }
    }
    return sum;
  }

  @Override
  public Z next() {
    return mSeq.next();
  }
}
