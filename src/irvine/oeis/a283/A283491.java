package irvine.oeis.a283;

import irvine.oeis.NeighborExceptionSequence;

/**
 * A283491
 * @author Gregory Morse
 */
public class A283491 extends NeighborExceptionSequence {

  /** Construct the sequence. */
  public A283491() {
    super(5, Directions.VERTICAL_ANTIDIAGONAL, true, true, 1, 0, 1, 2, 3);
  }
}
