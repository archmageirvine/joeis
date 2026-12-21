package irvine.oeis.a325;

import irvine.oeis.AdjacentPartCompositions;

/**
 * A325557 Number of compositions of n with equal differences up to sign.
 * @author Gregory Morse
 */
public class A325557 extends AdjacentPartCompositions {

  /** Construct the sequence. */
  public A325557() {
    super(0, Rule.SAME_STEP, Shape.LINEAR);
  }
}
