package irvine.oeis.a373;

import irvine.math.function.Functions;
import irvine.oeis.recur.GreedyAdjacentSequence;

/**
 * A373545 a(1) = 1, a(2) = 2; for n &gt; 2, a(n) is the smallest unused positive number that shares a factor with a(n-1) if a(n-1) is odd otherwise is coprime to a(n-1) if a(n-1) is even.
 * @author Gregory Morse
 */
public class A373545 extends GreedyAdjacentSequence {

  /** Construct the sequence. */
  public A373545() {
    super(2);
  }

  @Override
  protected boolean accept(final int n, final int older, final int last, final int k) {
    return (Functions.GCD.i(last, k) > 1) == ((last & 1) == 1);
  }
}
