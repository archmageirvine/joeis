package irvine.oeis.a214;

import irvine.oeis.recur.AdjacentDifferenceCompositions;

/**
 * A214255 Number of compositions of n where differences between neighboring parts are in {-2,...,2}.
 * @author Gregory Morse
 */
public class A214255 extends AdjacentDifferenceCompositions {

  /** Construct the sequence. */
  public A214255() {
    super(2, true, true);
  }
}
