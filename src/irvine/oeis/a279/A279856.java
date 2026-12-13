package irvine.oeis.a279;

import irvine.oeis.ColorOrbitNeighborArray;
import irvine.oeis.KingNeighborArray.Directions;

/**
 * A279856
 * @author Gregory Morse
 */
public class A279856 extends ColorOrbitNeighborArray {

  /** Construct the sequence. */
  public A279856() {
    super(1, 1, 3, Directions.VERTICAL, false, 1);
  }
}
