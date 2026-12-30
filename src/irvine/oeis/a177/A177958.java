package irvine.oeis.a177;

import irvine.math.function.Functions;
import irvine.oeis.recur.GreedyAdjacentSequence;

/**
 * A177958 a(n) = n for n &lt;= 6; for n &gt; 6, a(n) is the smallest number not already used such that gcd(a(n), a(n-1)) &gt;= 6.
 * @author Gregory Morse
 */
public class A177958 extends GreedyAdjacentSequence {

  /** Construct the sequence. */
  public A177958() {
    super(2);
  }

  @Override
  protected boolean accept(final int n, final int older, final int last, final int k) {
    return n <= 6 || Functions.GCD.i(last, k) >= 6;
  }
}
