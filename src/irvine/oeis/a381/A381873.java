package irvine.oeis.a381;

import irvine.math.function.Functions;
import irvine.oeis.recur.GreedyAdjacentSequence;

/**
 * A381873 a(1) = 1, a(2) = 2; for n &gt; 2, a(n) is the smallest unused positive number that shares a factor with a(n-1) while containing at most two distinct prime factors.
 * @author Gregory Morse
 */
public class A381873 extends GreedyAdjacentSequence {

  /** Construct the sequence. */
  public A381873() {
    super(2);
  }

  @Override
  protected int statistic(final int k) {
    return Functions.OMEGA.i(k);
  }

  @Override
  protected boolean accept(final int n, final int older, final int last, final int k) {
    return Functions.GCD.i(last, k) > 1 && value(k) <= 2;
  }
}
