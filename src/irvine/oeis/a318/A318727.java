package irvine.oeis.a318;

import irvine.oeis.AdjacentPartCompositions;

/**
 * A318727 Number of integer compositions of n where adjacent parts are indivisible (either way) and the last and first part are also indivisible (either way).
 * @author Gregory Morse
 */
public class A318727 extends AdjacentPartCompositions {

  /** Construct the sequence. */
  public A318727() {
    super(1, Rule.INCOMPARABLE, Shape.CIRCULAR, true);
  }
}
