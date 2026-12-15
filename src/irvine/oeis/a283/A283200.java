package irvine.oeis.a283;

import irvine.oeis.NeighborExceptionSequence;

/**
 * A283200
 * @author Gregory Morse
 */
public class A283200 extends NeighborExceptionSequence {

  /** Construct the sequence. */
  public A283200() {
    super(5, Directions.VERTICAL, true, true, 1, 0, 1, 2);
  }
}
