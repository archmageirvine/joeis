package irvine.oeis.a302;

import irvine.math.function.Functions;
import irvine.oeis.recur.GreedyAdjacentSequence;

/**
 * A302388 a(n) is the least positive integer not yet in the sequence in which the largest digit of a(n-3) appears among its digits; a(1)=1, a(2)=2, a(3)=3.
 * @author Gregory Morse
 */
public class A302388 extends GreedyAdjacentSequence {

  private int mThird = 0;

  /** Construct the sequence. */
  public A302388() {
    super(2);
  }

  @Override
  protected int statistic(final int k) {
    return Functions.SYNDROME.i(k);
  }

  @Override
  protected boolean accept(final int n, final int older, final int last, final int k) {
    if (n > 3 && (value(k) & (1 << Functions.DIGIT_MAX.i(mThird))) == 0) {
      return false;
    }
    mThird = older;
    return true;
  }
}
