package irvine.oeis.a279;

import irvine.oeis.ColorOrbitNeighborArray;
import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.triangle.ArraySelector;

/**
 * A279326 Number of nX5 0..2 arrays with no element equal to a strict majority of its king-move neighbors, with the exception of exactly one element, and with new values introduced in order 0 sequentially upwards.
 * @author Gregory Morse
 */
public class A279326 extends ArraySelector {

  /** Construct the sequence. */
  public A279326() {
    super(1, new ColorOrbitNeighborArray(3, Directions.KING, true, 1), 1, n -> new int[] {n, 5});
  }
}
