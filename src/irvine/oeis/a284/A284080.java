package irvine.oeis.a284;

import irvine.oeis.NeighborExceptionSequence;

/**
 * A284080
 * @author Gregory Morse
 */
public class A284080 extends NeighborExceptionSequence {

  /** Construct the sequence. */
  public A284080() {
    super(6, Directions.VERTICAL_BOTH_DIAGONALS, true, true, 2, 0, 1, 2, 3);
  }
}
