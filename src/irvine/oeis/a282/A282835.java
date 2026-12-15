package irvine.oeis.a282;

import irvine.oeis.NeighborExceptionSequence;

/**
 * A282835
 * @author Gregory Morse
 */
public class A282835 extends NeighborExceptionSequence {

  /** Construct the sequence. */
  public A282835() {
    super(5, Directions.KING, true, true, 2, 0, 1);
  }
}
