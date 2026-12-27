package irvine.oeis.a342;

import irvine.oeis.recur.PowerOfTwoNeighborCompositions;

/**
 * A342331 Number of compositions of n where each part after the first is either twice or half the prior part.
 * @author Gregory Morse
 */
public class A342331 extends PowerOfTwoNeighborCompositions {

  /** Construct the sequence. */
  public A342331() {
    super(false, false);
  }
}
