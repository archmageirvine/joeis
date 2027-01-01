package irvine.oeis.a358;

import irvine.math.function.Functions;
import irvine.oeis.recur.GreedyAdjacentSequence;

/**
 * A358534 Start with a(1)=1, a(2)=2. For n &gt; 2, put i=a(n-2), j=a(n-1). If gcd(i,j)=1, a(n) is the smallest unused positive k such that gcd(i,k)=1 and gcd(j,k)&gt;1. Otherwise take the smallest unused positive k such that gcd(i,k)&gt;1 and gcd(j,k)=1, or the smallest unused positive integer if no such k exists.
 * @author Gregory Morse
 */
public class A358534 extends GreedyAdjacentSequence {

  /** Construct the sequence. */
  public A358534() {
    super(2);
  }

  @Override
  protected int statistic(final int k) {
    return Functions.RAD.i(k);
  }

  @Override
  protected boolean accept(final int n, final int older, final int last, final int k) {
    if (Functions.GCD.i(older, last) == 1) {
      return Functions.GCD.i(older, k) == 1 && Functions.GCD.i(last, k) > 1;
    }
    // If every prime of older divides last, no eligible k exists.
    return last % value(older) == 0 || (Functions.GCD.i(older, k) > 1 && Functions.GCD.i(last, k) == 1);
  }
}
