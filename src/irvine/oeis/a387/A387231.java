package irvine.oeis.a387;

import irvine.math.function.Functions;
import irvine.oeis.recur.GreedyAdjacentSequence;

/**
 * A387231 a(1) = 1, a(2) = 2; for n &gt; 2, a(n) is the smallest unused positive number that shares a factor with a(n-1) if a(n-1) &gt; a(n-2), else it is coprime to a(n-1) if a(n-1) &lt; a(n-2).
 * @author Gregory Morse
 */
public class A387231 extends GreedyAdjacentSequence {

  /** Construct the sequence. */
  public A387231() {
    super(2);
  }

  @Override
  protected boolean accept(final int n, final int older, final int last, final int k) {
    return (Functions.GCD.i(last, k) > 1) == (last > older);
  }
}
