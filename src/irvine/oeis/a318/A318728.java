package irvine.oeis.a318;

import irvine.oeis.AdjacentPartCompositions;

/**
 * A318728 Number of cyclic compositions (necklaces of positive integers) summing to n that have only one part or whose adjacent parts (including the last with first) are coprime.
 * @author Gregory Morse
 */
public class A318728 extends AdjacentPartCompositions {

  /** Construct the sequence. */
  public A318728() {
    super(1, Rule.COPRIME, Shape.NECKLACE, true);
  }
}
