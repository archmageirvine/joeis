package irvine.oeis.a283;

import irvine.oeis.NeighborExceptionSequence;

/**
 * A283097
 * @author Gregory Morse
 */
public class A283097 extends NeighborExceptionSequence {

  /** Construct the sequence. */
  public A283097() {
    super(5, Directions.VERTICAL, true, true, 2, 0, 1);
  }
}
