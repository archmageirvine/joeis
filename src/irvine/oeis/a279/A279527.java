package irvine.oeis.a279;

import irvine.oeis.ColorOrbitNeighborArray;
import irvine.oeis.KingNeighborArray.Directions;

/**
 * A279527
 * @author Gregory Morse
 */
public class A279527 extends ColorOrbitNeighborArray {

  /** Construct the sequence. */
  public A279527() {
    super(1, 1, 3, Directions.VERTICAL, true, 1);
  }
}
