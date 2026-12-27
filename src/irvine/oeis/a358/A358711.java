package irvine.oeis.a358;

import java.util.Arrays;
import java.util.TreeSet;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A358711 Autobiographical numbers: let the k-th digit count the k-th nonnegative integer (A001477(k)) (possibly overlapping) occurrences in the term.
 * @author Sean A. Irvine
 * @author Gregory Morse
 */
public class A358711 extends FiniteSequence {

  private final int[] mDigits = new int[90];
  private final int[] mPairs = new int[100];
  private final TreeSet<Z> mTerms = new TreeSet<>();

  private void complete(final int pos, final int n, final int[] left) {
    final int last = mDigits[pos - 1];
    // Already specified counts must still be attainable from unused digits.
    for (int k = 10; k < pos; ++k) {
      final int need = mDigits[k] - mPairs[k];
      if (need < 0 || need > left[k % 10] || need > left[k / 10] + (last == k / 10 ? 1 : 0)) {
        return;
      }
    }
    if (pos == n) {
      Z t = Z.ZERO;
      for (int k = 0; k < n; ++k) {
        t = t.multiply(10).add(mDigits[k]);
      }
      mTerms.add(t);
      return;
    }
    for (int d = mPairs[pos]; d < 10; ++d) {
      if (left[d] > 0) {
        mDigits[pos] = d;
        --left[d];
        ++mPairs[10 * last + d];
        complete(pos + 1, n, left);
        --mPairs[10 * last + d];
        ++left[d];
      }
    }
  }

  private void search(final int k, final int n, final int balance) {
    if (k < 10) {
      // The first ten digits (padded by zeros for shorter numbers) sum to n.
      // Later digits count adjacent pairs starting with a nonzero digit.
      // Hence sum(i*d[i]) <= 2*n - d[0], and only i=0,1 contribute slack.
      for (int d = k == 0 ? 1 : 0; d < 10; ++d) {
        final int b = balance + Math.max(-1, k - 2) * d;
        if (b > 0) {
          break;
        }
        mDigits[k] = d;
        search(k + 1, n + d, b);
      }
    } else {
      final int[] left = Arrays.copyOf(mDigits, 10);
      for (int i = 0; i < Math.min(n, 10); ++i) {
        if (--left[mDigits[i]] < 0) {
          return;
        }
      }
      Arrays.fill(mPairs, 0);
      for (int i = 1; i < Math.min(n, 10); ++i) {
        ++mPairs[10 * mDigits[i - 1] + mDigits[i]];
      }
      complete(Math.min(n, 10), n, left);
    }
  }

  /** Construct the sequence. */
  public A358711() {
    super(1, FINITE, new int[0]);
    search(0, 0, 0);
    for (final Z n : mTerms) {
      add(n);
    }
  }
}
