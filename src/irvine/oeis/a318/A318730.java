package irvine.oeis.a318;

import irvine.oeis.AdjacentPartCompositions;

/**
 * A318730 Number of cyclic compositions (necklaces of positive integers) summing to n with adjacent parts (including the last and first part) being indivisible (either way).
 * @author Gregory Morse
 */
public class A318730 extends AdjacentPartCompositions {

  /** Construct the sequence. */
  public A318730() {
    super(1, Rule.INCOMPARABLE, Shape.NECKLACE, true);
  }
}
