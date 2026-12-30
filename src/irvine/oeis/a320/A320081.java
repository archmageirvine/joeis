package irvine.oeis.a320;

import irvine.math.function.Functions;
import irvine.oeis.recur.GreedyAdjacentSequence;

/**
 * A320081 Lexicographically earliest sequence of distinct terms such that the cumulative sum [a(1)+a(2)+a(3)+... a(n)] is a multiple of the cumulative sum of the digits used by [a(1)+a(2)+a(3)... +a(n)].
 * @author Gregory Morse
 */
public class A320081 extends GreedyAdjacentSequence {

  private long mSum = 3;
  private long mDigits = 3;

  /** Construct the sequence. */
  public A320081() {
    super(2);
  }

  @Override
  protected int statistic(final int k) {
    return Functions.DIGIT_SUM.i(k);
  }

  @Override
  protected boolean accept(final int n, final int older, final int last, final int k) {
    if ((mSum + k) % (mDigits + value(k)) != 0) {
      return false;
    }
    mSum += k;
    mDigits += value(k);
    return true;
  }
}
