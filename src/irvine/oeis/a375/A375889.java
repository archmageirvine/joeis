package irvine.oeis.a375;

import irvine.math.function.Functions;
import irvine.oeis.recur.GreedyAdjacentSequence;

/**
 * A375889 a(1) = 1, a(2) = 3; for n &gt; 2, a(n) is the smallest unused positive number such that a(n) shares a factor with a(n-1) and (a(n) AND a(n-1)) = min(a(n), a(n-1)), where AND is the binary AND operation.
 * @author Gregory Morse
 */
public class A375889 extends GreedyAdjacentSequence {

  /** Construct the sequence. */
  public A375889() {
    super(3);
  }

  @Override
  protected boolean accept(final int n, final int older, final int last, final int k) {
    return (k & last) == Math.min(k, last) && Functions.GCD.i(last, k) > 1;
  }
}
