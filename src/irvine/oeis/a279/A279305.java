package irvine.oeis.a279;

import irvine.oeis.ColorOrbitNeighborArray;
import irvine.oeis.KingNeighborArray.Directions;

/**
 * A279305
 * @author Gregory Morse
 */
public class A279305 extends ColorOrbitNeighborArray {

  /** Construct the sequence. */
  public A279305() {
    super(1, 1, 3, Directions.KING, true, 2);
  }
}
