package irvine.oeis.a283;

import irvine.oeis.NeighborExceptionSequence;

/**
 * A283384
 * @author Gregory Morse
 */
public class A283384 extends NeighborExceptionSequence {

  /** Construct the sequence. */
  public A283384() {
    super(6, Directions.VERTICAL_ANTIDIAGONAL, true, true, 2, 0, 1, 2);
  }
}
