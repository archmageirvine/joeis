package irvine.oeis.base;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.HashSet;
import java.util.Set;
import java.util.TreeSet;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * Lexicographic sequences of distinct positive integers with digit-constrained steps.
 * @author Gregory Morse
 */
public class DigitDifferenceSequence extends Sequence1 {
  /** Rules used for selecting steps. */
  public enum Mode {
    /** Each step digit must be present in the current value. */
    SET,
    /** Step digits must appear in order, and the path must be extendable. */
    SUBSEQUENCE,
    /** Step digit multiplicities are bounded, and the path must be extendable. */
    MULTISET,
    /** Step digits must appear consecutively; require the published one-step lookahead. */
    SUBSTRING
  }

  private final Mode mMode;
  private final Set<Z> mUsed = new HashSet<>();
  private Z mCurrent;
  private Z mMax = Z.ZERO;
  private Z mLeastUnused = Z.ONE;

  /**
   * Construct the sequence.
   * @param mode rule for allowable differences
   */
  protected DigitDifferenceSequence(final Mode mode) {
    mMode = mode;
  }

  private static int digitMask(final Z n) {
    int mask = 0;
    for (final char c : n.toString().toCharArray()) {
      mask |= 1 << (c - '0');
    }
    return mask;
  }

  private static void multiset(final int[] counts, final Z prefix, final Set<Z> results) {
    for (int d = prefix.isZero() ? 1 : 0; d < counts.length; ++d) {
      if (counts[d] != 0) {
        final Z next = prefix.multiply(10).add(d);
        results.add(next);
        --counts[d];
        multiset(counts, next, results);
        ++counts[d];
      }
    }
  }

  private TreeSet<Z> successors(final Z n) {
    final String s = n.toString();
    final Set<Z> steps = new HashSet<>();
    switch (mMode) {
      case SUBSTRING:
        for (int k = 0; k < s.length(); ++k) {
          if (s.charAt(k) != '0') {
            for (int j = k + 1; j <= s.length(); ++j) {
              steps.add(new Z(s.substring(k, j)));
            }
          }
        }
        break;
      case SUBSEQUENCE:
        for (final char c : s.toCharArray()) {
          final int d = c - '0';
          for (final Z prefix : new ArrayList<>(steps)) {
            steps.add(prefix.multiply(10).add(d));
          }
          if (d != 0) {
            steps.add(Z.valueOf(d));
          }
        }
        break;
      case MULTISET:
        final int[] counts = new int[10];
        for (final char c : s.toCharArray()) {
          ++counts[c - '0'];
        }
        multiset(counts, Z.ZERO, steps);
        break;
      default:
        throw new IllegalStateException("Expected a bounded set of steps");
    }
    final TreeSet<Z> results = new TreeSet<>();
    for (final Z d : steps) {
      final Z smaller = n.subtract(d);
      if (smaller.signum() > 0 && !mUsed.contains(smaller)) {
        results.add(smaller);
      }
      final Z larger = n.add(d);
      if (!mUsed.contains(larger)) {
        results.add(larger);
      }
    }
    return results;
  }

  private boolean extendable(final Z n) {
    if (mMode == Mode.SUBSTRING) {
      return !successors(n).isEmpty();
    }
    final Deque<Z> pending = new ArrayDeque<>();
    final Set<Z> seen = new HashSet<>();
    pending.add(n);
    seen.add(n);
    while (!pending.isEmpty()) {
      final Z v = pending.remove();
      // Reaching a value whose double is beyond the used prefix allows doubling forever.
      if (v.multiply2().compareTo(mMax) > 0) {
        return true;
      }
      for (final Z w : successors(v)) {
        if (seen.add(w)) {
          pending.add(w);
        }
      }
    }
    return false;
  }

  @Override
  public Z next() {
    final Z term;
    if (mCurrent == null) {
      term = Z.ONE;
    } else if (mMode == Mode.SET) {
      final int mask = digitMask(mCurrent);
      Z next = mLeastUnused;
      while (mUsed.contains(next) || (digitMask(mCurrent.subtract(next).abs()) & ~mask) != 0) {
        next = next.add(1);
      }
      term = next;
    } else {
      term = successors(mCurrent).stream().filter(this::extendable).findFirst().orElseThrow();
    }
    mCurrent = term;
    mMax = mMax.max(term);
    mUsed.add(term);
    while (mUsed.contains(mLeastUnused)) {
      mLeastUnused = mLeastUnused.add(1);
    }
    return term;
  }
}
