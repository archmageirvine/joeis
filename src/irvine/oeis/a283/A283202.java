package irvine.oeis.a283;

import irvine.oeis.NeighborExceptionSequence;

/**
 * A283202
 * @author Gregory Morse
 */
public class A283202 extends NeighborExceptionSequence {

  /** Construct the sequence. */
  public A283202() {
    super(7, Directions.VERTICAL, true, true, 1, 0, 1, 2);
  }
}
