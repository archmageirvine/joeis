package irvine.oeis.a282;

import irvine.oeis.NeighborExceptionSequence;

/**
 * A282478
 * @author Gregory Morse
 */
public class A282478 extends NeighborExceptionSequence {

  /** Construct the sequence. */
  public A282478() {
    super(5, Directions.KING, true, true, 2, 0, 1, 2, 3);
  }
}
