package irvine.oeis.a279;

import irvine.oeis.ColorOrbitNeighborArray;
import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.triangle.ArraySelector;

/**
 * A279304 Number of nX5 0..2 arrays with no element equal to a strict majority of its king-move neighbors, with the exception of exactly two elements, and with new values introduced in order 0 sequentially upwards.
 * @author Gregory Morse
 */
public class A279304 extends ArraySelector {

  /** Construct the sequence. */
  public A279304() {
    super(1, new ColorOrbitNeighborArray(3, Directions.KING, true, 2), 1, n -> new int[] {n, 5});
  }
}
