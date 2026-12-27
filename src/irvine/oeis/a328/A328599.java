package irvine.oeis.a328;

import irvine.oeis.AdjacentPartCompositions;

/**
 * A328599 Number of compositions of n with no part circularly followed by a divisor or a multiple.
 * @author Gregory Morse
 */
public class A328599 extends AdjacentPartCompositions {

  /** Construct the sequence. */
  public A328599() {
    super(0, Rule.INCOMPARABLE, Shape.CIRCULAR);
  }
}
