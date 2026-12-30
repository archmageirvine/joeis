package irvine.oeis.a300;

import irvine.math.function.Functions;
import irvine.oeis.recur.GreedyAdjacentSequence;

/**
 * A300907 a(n) is the least positive integer not yet in the sequence in which the largest digit of a(n-2) appears among its digits; a(1)=1, a(2)=2.
 * @author Gregory Morse
 */
public class A300907 extends GreedyAdjacentSequence {

  /** Construct the sequence. */
  public A300907() {
    super(2);
  }

  @Override
  protected int statistic(final int k) {
    return Functions.SYNDROME.i(k);
  }

  @Override
  protected boolean accept(final int n, final int older, final int last, final int k) {
    return (value(k) & (1 << Functions.DIGIT_MAX.i(older))) != 0;
  }
}
