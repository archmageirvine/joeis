package irvine.oeis.a325;

import irvine.oeis.AdjacentPartCompositions;

/**
 * A325558 Number of compositions of n with equal circular differences up to sign.
 * @author Gregory Morse
 */
public class A325558 extends AdjacentPartCompositions {

  /** Construct the sequence. */
  public A325558() {
    super(1, Rule.SAME_STEP, Shape.CIRCULAR);
  }
}
