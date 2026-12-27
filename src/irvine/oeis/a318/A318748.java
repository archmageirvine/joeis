package irvine.oeis.a318;

import irvine.oeis.AdjacentPartCompositions;

/**
 * A318748 Number of integer compositions of n that have only one part or whose consecutive parts are coprime and the last and first part are also coprime.
 * @author Gregory Morse
 */
public class A318748 extends AdjacentPartCompositions {

  /** Construct the sequence. */
  public A318748() {
    super(0, Rule.COPRIME, Shape.CIRCULAR, true);
  }
}
