package irvine.oeis.a280;

import irvine.oeis.ColorOrbitNeighborArray;
import irvine.oeis.KingNeighborArray.Directions;

/**
 * A280480
 * @author Gregory Morse
 */
public class A280480 extends ColorOrbitNeighborArray {

  /** Construct the sequence. */
  public A280480() {
    super(1, 1, 3, Directions.HORIZONTAL_ANTIDIAGONAL, false, 2);
  }
}
