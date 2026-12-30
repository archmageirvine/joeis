package irvine.oeis.a342;

import irvine.math.function.Functions;
import irvine.oeis.recur.GreedyAdjacentSequence;

/**
 * A342441 a(1) = 1; for n &gt; 1, a(n) is the least positive integer not occurring earlier such that a(n-1)+a(n) shares no digit with either a(n-1) or a(n).
 * @author Gregory Morse
 */
public class A342441 extends GreedyAdjacentSequence {

  /** Construct the sequence. */
  public A342441() {
    super(2);
  }

  @Override
  protected int statistic(final int k) {
    return Functions.SYNDROME.i(k);
  }

  @Override
  protected boolean accept(final int n, final int older, final int last, final int k) {
    return (Functions.SYNDROME.i((long) last + k) & (value(last) | value(k))) == 0;
  }
}
