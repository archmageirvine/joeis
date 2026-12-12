package irvine.oeis.a279;

import irvine.oeis.ColorOrbitNeighborArray;
import irvine.oeis.KingNeighborArray.Directions;

/**
 * A279805
 * @author Gregory Morse
 */
public class A279805 extends ColorOrbitNeighborArray {

  /** Construct the sequence. */
  public A279805() {
    super(1, 1, 3, Directions.VERTICAL_ANTIDIAGONAL, true, 1);
  }
}
