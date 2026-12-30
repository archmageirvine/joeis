package irvine.oeis.a356;

import irvine.math.function.Functions;
import irvine.oeis.recur.GreedyAdjacentSequence;

/**
 * A356432 a(1) = 1; for n &gt; 1, a(n) is the smallest positive number not occurring earlier that shares a factor with a(n-1) plus the number of divisors of a(n-1).
 * @author Gregory Morse
 */
public class A356432 extends GreedyAdjacentSequence {

  /** Construct the sequence. */
  public A356432() {
    super(2);
  }

  @Override
  protected int statistic(final int k) {
    return Functions.TAU.i(k);
  }

  @Override
  protected boolean accept(final int n, final int older, final int last, final int k) {
    return Functions.GCD.l((long) last + value(last), k) > 1;
  }
}
