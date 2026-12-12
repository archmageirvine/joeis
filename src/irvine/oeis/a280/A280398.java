package irvine.oeis.a280;

import irvine.oeis.ColorOrbitNeighborArray;
import irvine.oeis.KingNeighborArray.Directions;

/**
 * A280398
 * @author Gregory Morse
 */
public class A280398 extends ColorOrbitNeighborArray {

  /** Construct the sequence. */
  public A280398() {
    super(1, 1, 3, Directions.HORIZONTAL_ANTIDIAGONAL, false, 1);
  }
}
