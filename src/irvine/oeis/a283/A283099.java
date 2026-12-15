package irvine.oeis.a283;

import irvine.oeis.NeighborExceptionSequence;

/**
 * A283099
 * @author Gregory Morse
 */
public class A283099 extends NeighborExceptionSequence {

  /** Construct the sequence. */
  public A283099() {
    super(7, Directions.VERTICAL, true, true, 2, 0, 1);
  }
}
