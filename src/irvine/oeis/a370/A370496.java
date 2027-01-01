package irvine.oeis.a370;

import irvine.math.function.Functions;
import irvine.oeis.recur.GreedyAdjacentSequence;

/**
 * A370496 a(1) = 1, a(2) = 2; for n &gt; 2, a(n) is smallest unused number such that a(n) is coprime to a(n-1) and sopfr(a(n)) is coprime to sopfr(a(n-1)), where sopfr(k) is the sum of the primes dividing k, with repetition.
 * @author Gregory Morse
 */
public class A370496 extends GreedyAdjacentSequence {

  /** Construct the sequence. */
  public A370496() {
    this(2);
  }

  protected A370496(final int second) {
    super(second);
  }

  @Override
  protected int statistic(final int k) {
    return Functions.SOPFR.i(k);
  }

  @Override
  protected boolean accept(final int n, final int older, final int last, final int k) {
    return Functions.GCD.i(last, k) == 1 && Functions.GCD.i(value(last), value(k)) == 1;
  }
}
