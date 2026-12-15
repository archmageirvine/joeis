package irvine.oeis.a284;

import irvine.oeis.NeighborExceptionSequence;

/**
 * A284078
 * @author Gregory Morse
 */
public class A284078 extends NeighborExceptionSequence {

  /** Construct the sequence. */
  public A284078() {
    super(4, Directions.VERTICAL_BOTH_DIAGONALS, true, true, 2, 0, 1, 2, 3);
  }
}
