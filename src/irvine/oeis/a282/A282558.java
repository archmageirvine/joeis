package irvine.oeis.a282;

import irvine.oeis.NeighborExceptionSequence;

/**
 * A282558
 * @author Gregory Morse
 */
public class A282558 extends NeighborExceptionSequence {

  /** Construct the sequence. */
  public A282558() {
    super(6, Directions.KING, true, true, 1, 0, 1, 2);
  }
}
