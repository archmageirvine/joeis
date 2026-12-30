package irvine.oeis.a372;

import irvine.math.function.Functions;
import irvine.oeis.recur.GreedyAdjacentSequence;

/**
 * A372974 a(1) = 1, a(2) = 2; for n &gt; 2, a(n) is the smallest unused positive number such that a(n) is coprime to a(n-1) and omega(a(n)) does not equal omega(a(n-1)).
 * @author Gregory Morse
 */
public class A372974 extends GreedyAdjacentSequence {

  /** Construct the sequence. */
  public A372974() {
    super(2);
  }

  @Override
  protected int statistic(final int k) {
    return Functions.OMEGA.i(k);
  }

  @Override
  protected boolean accept(final int n, final int older, final int last, final int k) {
    return Functions.GCD.i(last, k) == 1 && value(k) != value(last);
  }
}
