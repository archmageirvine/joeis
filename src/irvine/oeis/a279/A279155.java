package irvine.oeis.a279;

import irvine.oeis.ColorOrbitNeighborArray;
import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.triangle.ArraySelector;

/**
 * A279155 Number of n X 5 0..1 arrays with no element equal to a strict majority of its king-move neighbors, with the exception of exactly one element, and with new values introduced in order 0 sequentially upwards.
 * @author Gregory Morse
 */
public class A279155 extends ArraySelector {

  /** Construct the sequence. */
  public A279155() {
    super(1, new ColorOrbitNeighborArray(2, Directions.KING, true, 1), 1, n -> new int[] {n, 5});
  }
}
