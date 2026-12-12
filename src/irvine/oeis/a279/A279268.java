package irvine.oeis.a279;

import irvine.oeis.ColorOrbitNeighborArray;
import irvine.oeis.KingNeighborArray.Directions;

/**
 * A279268
 * @author Gregory Morse
 */
public class A279268 extends ColorOrbitNeighborArray {

  /** Construct the sequence. */
  public A279268() {
    super(1, 1, 2, Directions.VERTICAL, true, 1);
  }
}
