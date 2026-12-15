package irvine.oeis.a282;

import irvine.oeis.NeighborExceptionSequence;

/**
 * A282479
 * @author Gregory Morse
 */
public class A282479 extends NeighborExceptionSequence {

  /** Construct the sequence. */
  public A282479() {
    super(6, Directions.KING, true, true, 2, 0, 1, 2, 3);
  }
}
