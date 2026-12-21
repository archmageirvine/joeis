package irvine.oeis.a318;

import irvine.oeis.AdjacentPartCompositions;

/**
 * A318729 Number of cyclic compositions (necklaces of positive integers) summing to n that have only one part or whose consecutive parts (including the last with first) are indivisible.
 * @author Gregory Morse
 */
public class A318729 extends AdjacentPartCompositions {

  /** Construct the sequence. */
  public A318729() {
    super(1, Rule.NO_DIVISOR, Shape.NECKLACE, true);
  }
}
