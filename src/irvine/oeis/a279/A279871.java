package irvine.oeis.a279;

import irvine.oeis.ColorOrbitNeighborArray;
import irvine.oeis.KingNeighborArray.Directions;

/**
 * A279871
 * @author Gregory Morse
 */
public class A279871 extends ColorOrbitNeighborArray {

  /** Construct the sequence. */
  public A279871() {
    super(1, 1, 3, Directions.VERTICAL, false, 2);
  }
}
