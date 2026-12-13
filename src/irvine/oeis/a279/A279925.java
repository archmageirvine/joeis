package irvine.oeis.a279;

import irvine.oeis.ColorOrbitNeighborArray;
import irvine.oeis.KingNeighborArray.Directions;

/**
 * A279925
 * @author Gregory Morse
 */
public class A279925 extends ColorOrbitNeighborArray {

  /** Construct the sequence. */
  public A279925() {
    super(1, 1, 3, Directions.VERTICAL_ANTIDIAGONAL, true, 2);
  }
}
