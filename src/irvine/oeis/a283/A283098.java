package irvine.oeis.a283;

import irvine.oeis.NeighborExceptionSequence;

/**
 * A283098
 * @author Gregory Morse
 */
public class A283098 extends NeighborExceptionSequence {

  /** Construct the sequence. */
  public A283098() {
    super(6, Directions.VERTICAL, true, true, 2, 0, 1);
  }
}
