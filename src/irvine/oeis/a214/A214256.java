package irvine.oeis.a214;

import irvine.oeis.recur.AdjacentDifferenceCompositions;

/**
 * A214256 Number of compositions of n where differences between neighboring parts are in {-2,-1,1,2}.
 * @author Gregory Morse
 */
public class A214256 extends AdjacentDifferenceCompositions {

  /** Construct the sequence. */
  public A214256() {
    super(2, true, false);
  }
}
