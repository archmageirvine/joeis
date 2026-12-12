package irvine.oeis.a280;

import irvine.oeis.ColorOrbitNeighborArray;
import irvine.oeis.KingNeighborArray.Directions;

/**
 * A280217
 * @author Gregory Morse
 */
public class A280217 extends ColorOrbitNeighborArray {

  /** Construct the sequence. */
  public A280217() {
    super(1, 1, 3, Directions.VERTICAL_ANTIDIAGONAL, false, 2);
  }
}
