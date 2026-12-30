package irvine.oeis.a365;

import irvine.math.function.Functions;
import irvine.oeis.recur.GreedyAdjacentSequence;

/**
 * A365117 a(1) = 1. Thereafter a(n) is the least novel multiple m of the smallest prime which does not divide a(n-1) and such that m is coprime to a(n-1).
 * @author Gregory Morse
 */
public class A365117 extends GreedyAdjacentSequence {

  /** Construct the sequence. */
  public A365117() {
    super(2);
  }

  @Override
  protected boolean accept(final int n, final int older, final int last, final int k) {
    int p = 2;
    while (last % p == 0) {
      ++p;
    }
    return k % p == 0 && Functions.GCD.i(last, k) == 1;
  }
}
