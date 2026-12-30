package irvine.oeis.a379;

import irvine.math.function.Functions;
import irvine.oeis.recur.GreedyAdjacentSequence;

/**
 * A379248 a(1) = 1, a(2) = 2, for a(n) &gt; 2, a(n) is the smallest unused positive number that shares a factor with a(n-1) while no exponent of each distinct prime factor of a(n) is the same as the exponent of the same prime factor of a(n-1).
 * @author Gregory Morse
 */
public class A379248 extends GreedyAdjacentSequence {

  protected boolean allowed(final int delta) {
    return delta != 0;
  }

  protected boolean different(final int a, final int b) {
    int m = a;
    while (m > 1) {
      final int p = value(m);
      if (!allowed(Functions.VALUATION.i(m, p) - Functions.VALUATION.i(b, p))) {
        return false;
      }
      do {
        m /= p;
      } while (m % p == 0);
    }
    return true;
  }

  /** Construct the sequence. */
  public A379248() {
    super(2);
  }

  @Override
  protected int statistic(final int k) {
    return Functions.LPF.i(k);
  }

  @Override
  protected boolean accept(final int n, final int older, final int last, final int k) {
    return Functions.GCD.i(last, k) > 1 && different(k, last);
  }
}
