package irvine.oeis.a251;

import irvine.math.function.Functions;
import irvine.oeis.recur.GreedyAdjacentSequence;

/**
 * A251622 a(1) = 1; a(2) = 2; for n &gt; 2, a(n) = smallest number not already used which shares a factor with a(n-1) or a(n-2).
 * @author Gregory Morse
 */
public class A251622 extends GreedyAdjacentSequence {

  /** Construct the sequence. */
  public A251622() {
    super(2);
  }

  @Override
  protected boolean accept(final int n, final int older, final int last, final int k) {
    return Functions.GCD.i(k, last) > 1 || Functions.GCD.i(k, older) > 1;
  }
}
