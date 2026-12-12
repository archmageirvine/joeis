package irvine.oeis.a279;

import irvine.oeis.ColorOrbitNeighborArray;
import irvine.oeis.KingNeighborArray.Directions;

/**
 * A279327
 * @author Gregory Morse
 */
public class A279327 extends ColorOrbitNeighborArray {

  /** Construct the sequence. */
  public A279327() {
    super(1, 1, 3, Directions.KING, true, 1);
  }
}
