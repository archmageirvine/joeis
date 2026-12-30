package irvine.oeis.a374;

import irvine.math.function.Functions;
import irvine.oeis.recur.GreedyAdjacentSequence;

/**
 * A374739 a(1) = 1, a(2) = 4; for n &gt; 2, a(n) is the smallest unused positive number that shares a factor with a(n-1) while a(n)/gcd(a(n),a(n-1)) does not equal any previous term.
 * @author Gregory Morse
 */
public class A374739 extends GreedyAdjacentSequence {

  /** Construct the sequence. */
  public A374739() {
    super(4);
  }

  @Override
  protected boolean accept(final int n, final int older, final int last, final int k) {
    final int d = Functions.GCD.i(last, k);
    return d > 1 && !used(k / d);
  }
}
