package irvine.oeis.a328;

import irvine.oeis.AdjacentPartCompositions;

/**
 * A328600 Number of necklace compositions of n with no part circularly followed by a divisor.
 * @author Gregory Morse
 */
public class A328600 extends AdjacentPartCompositions {

  /** Construct the sequence. */
  public A328600() {
    super(1, Rule.NO_DIVISOR, Shape.NECKLACE);
  }
}
