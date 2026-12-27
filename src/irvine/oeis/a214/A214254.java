package irvine.oeis.a214;

import irvine.oeis.recur.AdjacentDifferenceCompositions;

/**
 * A214254 Number of compositions of n where differences between neighboring parts are in {-2,2}.
 * @author Gregory Morse
 */
public class A214254 extends AdjacentDifferenceCompositions {

  /** Construct the sequence. */
  public A214254() {
    super(2, false, false);
  }
}
