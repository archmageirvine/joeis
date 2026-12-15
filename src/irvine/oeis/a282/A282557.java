package irvine.oeis.a282;

import irvine.oeis.NeighborExceptionSequence;

/**
 * A282557
 * @author Gregory Morse
 */
public class A282557 extends NeighborExceptionSequence {

  /** Construct the sequence. */
  public A282557() {
    super(5, Directions.KING, true, true, 1, 0, 1, 2);
  }
}
