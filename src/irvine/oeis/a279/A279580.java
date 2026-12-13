package irvine.oeis.a279;

import irvine.oeis.ColorOrbitNeighborArray;
import irvine.oeis.KingNeighborArray.Directions;

/**
 * A279580
 * @author Gregory Morse
 */
public class A279580 extends ColorOrbitNeighborArray {

  /** Construct the sequence. */
  public A279580() {
    super(1, 1, 3, Directions.HORIZONTAL_ANTIDIAGONAL, true, 1);
  }
}
