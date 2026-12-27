package irvine.oeis.a214;

import irvine.oeis.recur.AdjacentDifferenceCompositions;

/**
 * A214248 Number A(n,k) of compositions of n where differences between neighboring parts are in {-k,...,k}; square array A(n,k), n&gt;=0, k&gt;=0, read by antidiagonals.
 * @author Gregory Morse
 */
public class A214248 extends AdjacentDifferenceCompositions {

  /** Construct the sequence. */
  public A214248() {
    super(-1, true, true);
  }
}
