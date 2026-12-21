package irvine.oeis.a328;

import irvine.oeis.AdjacentPartCompositions;

/**
 * A328601 Number of necklace compositions of n with no part circularly followed by a divisor or a multiple.
 * @author Gregory Morse
 */
public class A328601 extends AdjacentPartCompositions {

  /** Construct the sequence. */
  public A328601() {
    super(1, Rule.INCOMPARABLE, Shape.NECKLACE);
  }
}
