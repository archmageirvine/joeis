package irvine.oeis.a325;

import irvine.oeis.AdjacentPartCompositions;

/**
 * A325588 Number of necklace compositions of n with equal circular differences up to sign.
 * @author Gregory Morse
 */
public class A325588 extends AdjacentPartCompositions {

  /** Construct the sequence. */
  public A325588() {
    super(1, Rule.SAME_STEP, Shape.NECKLACE);
  }
}
