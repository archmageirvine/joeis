package irvine.oeis.a342;

import irvine.oeis.recur.PowerOfTwoNeighborCompositions;

/**
 * A342340 Number of compositions of n where each part after the first is either twice, half, or equal to the prior part.
 * @author Gregory Morse
 */
public class A342340 extends PowerOfTwoNeighborCompositions {

  /** Construct the sequence. */
  public A342340() {
    super(true, false);
  }
}
