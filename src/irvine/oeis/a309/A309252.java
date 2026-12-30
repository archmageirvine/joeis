package irvine.oeis.a309;

import irvine.oeis.recur.GreedyAdjacentSequence;

/**
 * A309252 a(n) is the least number not in the sequence so far and whose absolute difference from a(n-1) is not in the sequence so far, with a(1) = 1 and a(2) = 2.
 * @author Gregory Morse
 */
public class A309252 extends GreedyAdjacentSequence {

  /** Construct the sequence. */
  public A309252() {
    super(2);
  }

  @Override
  protected boolean accept(final int n, final int older, final int last, final int k) {
    return !used(Math.abs(k - last));
  }
}
