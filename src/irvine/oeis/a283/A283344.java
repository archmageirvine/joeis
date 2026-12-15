package irvine.oeis.a283;

import irvine.oeis.NeighborExceptionSequence;

/**
 * A283344
 * @author Gregory Morse
 */
public class A283344 extends NeighborExceptionSequence {

  /** Construct the sequence. */
  public A283344() {
    super(5, Directions.VERTICAL_ANTIDIAGONAL, true, true, 1, 0, 1, 2);
  }
}
