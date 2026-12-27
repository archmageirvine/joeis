package irvine.oeis.a214;

import irvine.oeis.recur.AdjacentDifferenceCompositions;

/**
 * A214246 Number A(n,k) of compositions of n where differences between neighboring parts are in {-k,0,k}; square array A(n,k), n&gt;=0, k&gt;=0, read by antidiagonals.
 * @author Gregory Morse
 */
public class A214246 extends AdjacentDifferenceCompositions {

  /** Construct the sequence. */
  public A214246() {
    super(-1, false, true);
  }
}
