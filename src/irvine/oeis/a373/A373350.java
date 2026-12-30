package irvine.oeis.a373;

import irvine.math.function.Functions;
import irvine.oeis.recur.GreedyAdjacentSequence;

/**
 * A373350 a(1) = 1, a(2) = 2; for n &gt; 2, a(n) is the smallest unused positive number such that omega(a(n)) does not equal omega(a(n-1)) or omega(a(n-2)).
 * @author Gregory Morse
 */
public class A373350 extends GreedyAdjacentSequence {

  /** Construct the sequence. */
  public A373350() {
    super(2);
  }

  @Override
  protected int statistic(final int k) {
    return Functions.OMEGA.i(k);
  }

  @Override
  protected boolean accept(final int n, final int older, final int last, final int k) {
    return value(k) != value(last) && value(k) != value(older);
  }
}
