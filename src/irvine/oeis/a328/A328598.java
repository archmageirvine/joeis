package irvine.oeis.a328;

import irvine.oeis.AdjacentPartCompositions;

/**
 * A328598 Number of compositions of n with no part circularly followed by a divisor.
 * @author Gregory Morse
 */
public class A328598 extends AdjacentPartCompositions {

  /** Construct the sequence. */
  public A328598() {
    super(0, Rule.NO_DIVISOR, Shape.CIRCULAR);
  }
}
