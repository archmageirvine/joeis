package irvine.oeis.a283;

import irvine.oeis.NeighborExceptionSequence;

/**
 * A283201
 * @author Gregory Morse
 */
public class A283201 extends NeighborExceptionSequence {

  /** Construct the sequence. */
  public A283201() {
    super(6, Directions.VERTICAL, true, true, 1, 0, 1, 2);
  }
}
