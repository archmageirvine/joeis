package irvine.oeis.a380;

import irvine.math.function.Functions;
import irvine.oeis.recur.GreedyAdjacentSequence;

/**
 * A380671 a(n) is the smallest number not yet in the sequence which is coprime to n and shares at least one decimal digit with n.
 * @author Gregory Morse
 */
public class A380671 extends GreedyAdjacentSequence {

  /** Construct the sequence. */
  public A380671() {
    super(21);
  }

  @Override
  protected int statistic(final int k) {
    return Functions.SYNDROME.i(k);
  }

  @Override
  protected boolean accept(final int n, final int older, final int last, final int k) {
    return Functions.GCD.i(k, n) == 1 && (value(k) & value(n)) != 0;
  }
}
