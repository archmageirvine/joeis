package irvine.oeis.a370;

import irvine.math.function.Functions;
import irvine.oeis.recur.GreedyAdjacentSequence;

/**
 * A370502 a(1) = 1; for n &gt; 1, a(n) is the smallest unused positive number such that sopfr(|a(n) - a(n-1)|) = sopfr(a(n) + a(n-1)), where sopfr(k) is the sum of the primes dividing k, with repetition.
 * @author Gregory Morse
 */
public class A370502 extends GreedyAdjacentSequence {

  /** Construct the sequence. */
  public A370502() {
    super(11);
  }

  @Override
  protected int statistic(final int k) {
    return Functions.SOPFR.i(k);
  }

  @Override
  protected boolean accept(final int n, final int older, final int last, final int k) {
    return value(Math.abs(last - k)) == value(Math.addExact(last, k));
  }
}
