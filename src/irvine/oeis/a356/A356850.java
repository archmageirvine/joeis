package irvine.oeis.a356;

import irvine.math.function.Functions;
import irvine.oeis.recur.GreedyAdjacentSequence;
import irvine.util.array.DynamicIntArray;

/**
 * A356850 a(1) = 1, a(2) = 2; for n &gt; 2, a(n) is the smallest positive number not occurring earlier such that a(n) is coprime to the previous Omega(a(n)) terms.
 * @author Gregory Morse
 */
public class A356850 extends GreedyAdjacentSequence {

  private final DynamicIntArray mTerms = new DynamicIntArray();
  private final boolean mShare;
  private final boolean mUseLast;

  protected A356850(final boolean share, final boolean useLast) {
    super(2);
    mTerms.set(1, 1);
    mShare = share;
    mUseLast = useLast;
  }

  /** Construct the sequence. */
  public A356850() {
    this(false, false);
  }

  @Override
  protected int statistic(final int k) {
    return Functions.BIG_OMEGA.i(k);
  }

  @Override
  protected boolean accept(final int n, final int older, final int last, final int k) {
    mTerms.set(n - 1, last);
    if (mShare && n == 3) {
      return k == 4;
    }
    final int count = Math.min(n - 1, value(mUseLast ? last : k));
    for (int j = 1; j <= count; ++j) {
      if ((Functions.GCD.i(k, mTerms.get(n - j)) > 1) != mShare) {
        return false;
      }
    }
    return true;
  }
}
