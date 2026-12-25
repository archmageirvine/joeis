package irvine.oeis.recur;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.function.IntFunction;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * Coupled recurrence with a least-unused positive integer in the second column.
 * @author Gregory Morse
 */
public class ComplementaryPair extends Sequence0 {
  /** Recurrence used to advance the first column. */
  @FunctionalInterface
  protected interface Rule {
    /**
     * Compute the next first-column term.
     * @param n index
     * @param a first column
     * @param b second column
     * @return first-column term
     */
    Z at(int n, IntFunction<Z> a, IntFunction<Z> b);
  }

  private final List<Z> mA = new ArrayList<>();
  private final List<Z> mB = new ArrayList<>();
  private final Set<Z> mUsed = new HashSet<>();
  private final Rule mRule;
  private final boolean mSecond;
  private Z mLeast = Z.ONE;
  private int mN = -1;

  /**
   * Choose the seeds and first-column rule.
   * @param a first-column seeds
   * @param b second-column seeds
   * @param second whether to return the second column
   * @param rule first-column recurrence
   */
  protected ComplementaryPair(final int[] a, final int[] b, final boolean second, final Rule rule) {
    mRule = rule;
    mSecond = second;
    for (final int v : a) {
      mA.add(Z.valueOf(v));
      mUsed.add(Z.valueOf(v));
    }
    for (final int v : b) {
      mB.add(Z.valueOf(v));
      mUsed.add(Z.valueOf(v));
    }
  }

  /**
   * Choose the convolution recurrence with a linear additive term.
   * @param first a(0)
   * @param second a(1)
   * @param complement b(0)
   * @param initial first first-column index in the convolution
   * @param bias constant additive term
   * @param linear coefficient of the additive index term
   */
  public ComplementaryPair(final int first, final int second, final int complement, final int initial, final int bias, final int linear) {
    this(new int[] {first, second}, new int[] {complement}, false, (n, a, b) -> {
      Z total = Z.valueOf(bias + (long) linear * n);
      for (int k = initial; k < n; ++k) {
        total = total.add(a.apply(k).multiply(b.apply(n - 1 - k)));
      }
      return total;
    });
  }

  /**
   * Return the requested term of the second column.
   * @param n second-column index
   * @return second-column term
   */
  public Z complement(final int n) {
    while (mB.size() <= n) {
      final int k = mB.size();
      if (k >= mA.size()) {
        final Z next = mRule.at(k, mA::get, mB::get);
        mA.add(next);
        mUsed.add(next);
      }
      while (mUsed.remove(mLeast)) {
        mLeast = mLeast.add(1);
      }
      mB.add(mLeast);
      mLeast = mLeast.add(1);
    }
    return mB.get(n);
  }

  @Override
  public Z next() {
    ++mN;
    if (mSecond) {
      return complement(mN);
    }
    if (mN >= mA.size()) {
      complement(mN);
    }
    return mA.get(mN);
  }
}
