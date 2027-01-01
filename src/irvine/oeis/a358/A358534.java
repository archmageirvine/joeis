package irvine.oeis.a358;

import irvine.math.function.Functions;
import irvine.oeis.recur.GreedyAdjacentSequence;

/**
 * A358534 Start with a(1)=1, a(2)=2. Thereafter, if gcd(a(n-2),a(n-1)) = 1 then a(n) is the smallest unused k such that gcd(a(n-2),k) &gt; 1 and gcd(a(n-1),k) = 1, otherwise a(n) is the smallest unused k such that gcd(a(n-2),k) = 1 and gcd(a(n-1),k) &gt; 1. If the latter is impossible, then a(n) = smallest missing number u. (See comments.).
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
