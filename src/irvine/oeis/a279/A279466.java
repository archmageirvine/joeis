package irvine.oeis.a279;

import irvine.oeis.ColorOrbitNeighborArray;
import irvine.oeis.KingNeighborArray.Directions;

/**
 * A279466
 * @author Gregory Morse
 */
public class A279466 extends ColorOrbitNeighborArray {

  /** Construct the sequence. */
  public A279466() {
    super(1, 1, 2, Directions.VERTICAL_ANTIDIAGONAL, true, 1);
  }
}
