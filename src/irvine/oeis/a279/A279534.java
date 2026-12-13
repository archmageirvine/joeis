package irvine.oeis.a279;

import irvine.oeis.ColorOrbitNeighborArray;
import irvine.oeis.KingNeighborArray.Directions;

/**
 * A279534
 * @author Gregory Morse
 */
public class A279534 extends ColorOrbitNeighborArray {

  /** Construct the sequence. */
  public A279534() {
    super(1, 1, 3, Directions.VERTICAL, true, 2);
  }
}
