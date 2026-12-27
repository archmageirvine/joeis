package irvine.oeis.a013;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import irvine.math.MemoryFunctionIntArray;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A013976 Number of tournaments on n nodes with a unique winner.
 * @author Gregory Morse
 */
public class A013976 extends Sequence1 {

  private final int mMargin;
  private final List<Z[]> mChoose = new ArrayList<>();
  private int mN = 0;

  /**
   * Construct the sequence.
   * @param margin required winning margin
   */
  protected A013976(final int margin) {
    mMargin = margin;
  }

  /** Construct the sequence. */
  public A013976() {
    this(1);
  }

  // Count labeled tournaments with sorted upper bounds on the scores.
  private final MemoryFunctionIntArray<Z> mCount = new MemoryFunctionIntArray<>() {
    @Override
    protected String getKey(final int[] caps) {
      // One character per score bound, including the impossible bound -1.
      if (caps.length > Character.MAX_VALUE) {
        return super.getKey(caps);
      }
      final char[] key = new char[caps.length];
      for (int k = 0; k < key.length; ++k) {
        key[k] = (char) (caps[k] + 1);
      }
      return new String(key);
    }

    @Override
    protected Z compute(final int[] caps) {
      final int n = caps.length;
      if (n == 0 || caps[0] >= n - 1) {
        return Z.ONE.shiftLeft((long) n * (n - 1) / 2);
      }
      long sum = 0;
      for (int j = 0; j < n; ++j) {
        sum += caps[j];
        if (sum < (long) j * (j + 1) / 2) {
          return Z.ZERO;
        }
      }
      // The remaining players need at least one win per game among them.
      final int slack = (int) Math.min(n, sum - (long) n * (n - 1) / 2);
      return play(caps, 1, caps[0], slack, new int[n - 1]);
    }
  };

  // Remove player 0. Of a group of opponents with equal bounds, choose
  // k to lose to player 0. The others have used up one of their wins.
  private Z play(final int[] caps, final int i, final int wins, final int slack, final int[] next) {
    if (i == caps.length) {
      return mCount.get(next);
    }
    int j = i + 1;
    while (j < caps.length && caps[j] == caps[i]) {
      ++j;
    }
    final int size = j - i;
    final Z[] choices = mChoose.get(size);
    if (caps[i] == caps.length - 1) {
      // All remaining opponents are unconstrained, irrespective of outcome.
      Arrays.fill(next, i - 1, next.length, caps.length - 2);
      Z ways = Z.ZERO;
      for (int k = 0; k <= Math.min(size, wins); ++k) {
        ways = ways.add(choices[k]);
      }
      return ways.multiply(mCount.get(next));
    }
    final int min = caps[i] == 0 ? size : Math.max(0, wins - slack - (caps.length - j));
    Z sum = Z.ZERO;
    for (int k = min; k <= Math.min(size, wins); ++k) {
      Arrays.fill(next, i - 1, j - 1 - k, caps[i] - 1);
      Arrays.fill(next, j - 1 - k, j - 1, caps[i]);
      sum = sum.add(play(caps, j, wins - k, slack, next).multiply(choices[k]));
    }
    return sum;
  }

  @Override
  public Z next() {
    final Z[] choices = new Z[++mN];
    for (int k = 0; k < mN; ++k) {
      choices[k] = Binomial.binomial(mN - 1, k);
    }
    mChoose.add(choices);
    // Fix the winner and its w victories, then bound the remaining scores.
    final int[] caps = new int[mN - 1];
    Z sum = Z.ZERO;
    for (int w = mN / 2; w < mN; ++w) {
      Arrays.fill(caps, 0, mN - 1 - w, w - mMargin - 1);
      Arrays.fill(caps, mN - 1 - w, mN - 1, Math.min(w - mMargin, mN - 2));
      sum = sum.add(mCount.get(caps).multiply(choices[w]));
    }
    return sum.multiply(mN);
  }
}
