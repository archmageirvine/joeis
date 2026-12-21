package irvine.oeis.a325;

import irvine.oeis.AdjacentPartCompositions;

/**
 * A325591 Number of compositions of n with circular differences all equal to 1, 0, or -1.
 * @author Gregory Morse
 */
public class A325591 extends AdjacentPartCompositions {

  /** Construct the sequence. */
  public A325591() {
    super(1, Rule.SMALL_STEP, Shape.CIRCULAR);
  }
}
