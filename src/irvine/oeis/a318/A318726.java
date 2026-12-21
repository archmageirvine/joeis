package irvine.oeis.a318;

import irvine.oeis.AdjacentPartCompositions;

/**
 * A318726 Number of integer compositions of n that have only one part or whose consecutive parts are indivisible and the last and first part are also indivisible.
 * @author Gregory Morse
 */
public class A318726 extends AdjacentPartCompositions {

  /** Construct the sequence. */
  public A318726() {
    super(1, Rule.NO_DIVISOR, Shape.CIRCULAR, true);
  }
}
