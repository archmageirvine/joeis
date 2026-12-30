package irvine.oeis.a383;

import java.util.ArrayList;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A383253 Number of compositions of n with parts in standard order.
 * @author Gregory Morse
 */
public class A383253 extends Sequence0 {

  private final boolean mColored;
  private final boolean mCarlitz;
  private final boolean mPalindrome;
  // For maximum part m, retain the last m+2 weights. Column zero
  // is the total, other columns count words ending with that part.
  private final ArrayList<Z[][]> mRows = new ArrayList<>();
  private final ArrayList<Z> mCounts = new ArrayList<>();
  private int mN = -1;

  protected A383253(final boolean colored, final boolean carlitz, final boolean palindrome) {
    mColored = colored;
    mCarlitz = carlitz;
    mPalindrome = palindrome;
    mRows.add(new Z[2][]);
  }

  /** Construct the sequence. */
  public A383253() {
    this(false, false, false);
  }

  private void add(final int n, final Z count) {
    while (mCounts.size() <= n) {
      mCounts.add(Z.ZERO);
    }
    mCounts.set(n, mCounts.get(n).add(count));
  }

  private void step(final int n) {
    for (int m = 0; (long) m * (m + 1) <= 2L * n; ++m) {
      if (mRows.size() == m) {
        mRows.add(new Z[m + 2][]);
      }
      final Z[][] rows = mRows.get(m);
      final Z[] counts = new Z[m + 1];
      Z total = n == 0 ? Z.ONE : Z.ZERO;
      for (int j = 1; j <= m; ++j) {
        final Z[] prev = rows[(n - j) % rows.length];
        Z ways = prev == null ? Z.ZERO : mCarlitz ? prev[0].subtract(prev[j]) : prev[0];
        if (j == m) {
          // A new maximum can only be one more than the old maximum.
          final Z[][] smaller = mRows.get(m - 1);
          ways = ways.add(smaller[(n - m) % smaller.length][0]);
        }
        counts[j] = mColored ? ways.multiply(j) : ways;
        total = total.add(counts[j]);
      }
      counts[0] = total;
      rows[n % rows.length] = counts;
      if (!mPalindrome) {
        add(n, total);
      } else {
        // Mirror the left half, with an optional central part.
        if (!mCarlitz || n == 0) {
          add(2 * n, total);
        }
        for (int j = 1; j <= m + 1; ++j) {
          add(2 * n + j, mCarlitz && j <= m ? total.subtract(counts[j]) : total);
        }
      }
    }
  }

  @Override
  public Z next() {
    ++mN;
    if (!mPalindrome || (mN & 1) == 0) {
      step(mPalindrome ? mN / 2 : mN);
    }
    return mCounts.get(mN);
  }
}
