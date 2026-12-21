package irvine.oeis.a325;

import irvine.oeis.AdjacentPartCompositions;

/**
 * A325590 Number of necklace compositions of n with circular differences all equal to 1 or -1.
 * @author Gregory Morse
 */
public class A325590 extends AdjacentPartCompositions {

  /** Construct the sequence. */
  public A325590() {
    super(1, Rule.UNIT_STEP, Shape.NECKLACE);
  }
}
