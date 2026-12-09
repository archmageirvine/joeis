package irvine.oeis.a279;

import irvine.oeis.ColorOrbitNeighborArray;
import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.triangle.ArraySelector;

/**
 * A279900 Number of nX6 0..2 arrays with no element unequal to a strict majority of its king-move neighbors, with the exception of exactly one element, and with new values introduced in order 0 sequentially upwards.
 * @author Gregory Morse
 */
public class A279900 extends ArraySelector {

  /** Construct the sequence. */
  public A279900() {
    super(1, new ColorOrbitNeighborArray(3, Directions.KING, false, 1), 1, n -> new int[] {n, 6});
  }
}
