package irvine.oeis.a270;

import irvine.math.function.Functions;
import irvine.oeis.recur.GreedyAdjacentSequence;

/**
 * A270139 a(n)=n when n&lt;=3, otherwise a(n) is the smallest unused positive integer which is not coprime to the two previous terms.
 * @author Gregory Morse
 */
public class A270139 extends GreedyAdjacentSequence {

  /** Construct the sequence. */
  public A270139() {
    super(2);
  }

  @Override
  protected boolean accept(final int n, final int older, final int last, final int k) {
    return n == 3 || (Functions.GCD.i(last, k) > 1 && Functions.GCD.i(older, k) > 1);
  }
}
