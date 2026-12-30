package irvine.oeis.a380;

import irvine.math.function.Functions;
import irvine.oeis.recur.GreedyAdjacentSequence;

/**
 * A380876 a(1) = 1; a(2) = 4; for n &gt; 2, a(n) = least unused positive y such that gcd(y,n-1) &gt; 1 and |y-n| &gt; 1.
 * @author Gregory Morse
 */
public class A380876 extends GreedyAdjacentSequence {

  /** Construct the sequence. */
  public A380876() {
    super(4);
  }

  @Override
  protected boolean accept(final int n, final int older, final int last, final int k) {
    return Math.abs(k - n) > 1 && Functions.GCD.i(k, n - 1) > 1;
  }
}
