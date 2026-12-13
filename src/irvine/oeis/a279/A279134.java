package irvine.oeis.a279;

import irvine.oeis.ColorOrbitNeighborArray;
import irvine.oeis.KingNeighborArray.Directions;

/**
 * A279134
 * @author Gregory Morse
 */
public class A279134 extends ColorOrbitNeighborArray {

  /** Construct the sequence. */
  public A279134() {
    super(1, 1, 2, Directions.VERTICAL, true, 2);
  }
}
