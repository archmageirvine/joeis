package irvine.oeis.a370;

import irvine.math.function.Functions;
import irvine.oeis.recur.GreedyAdjacentSequence;

/**
 * A370500 a(1) = 1, a(2) = 2; for n &gt; 2, a(n) is the smallest unused positive number such that a(n) does not share a factor with a(n-1) but sopfr(a(n)) does share a factor with sopfr(a(n-1)), where sopfr(k) is the sum of the primes dividing k, with repetition.
 * @author Gregory Morse
 */
public class A370500 extends GreedyAdjacentSequence {

  /** Construct the sequence. */
  public A370500() {
    super(2);
  }

  @Override
  protected int statistic(final int k) {
    return Functions.SOPFR.i(k);
  }

  @Override
  protected boolean accept(final int n, final int older, final int last, final int k) {
    return Functions.GCD.i(last, k) == 1 && Functions.GCD.i(value(last), value(k)) > 1;
  }
}
