package irvine.oeis.a279;

import irvine.oeis.ColorOrbitNeighborArray;
import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.triangle.ArraySelector;

/**
 * A279266 Number of nX6 0..1 arrays with no element equal to a strict majority of its horizontal and vertical neighbors, with the exception of exactly one element, and with new values introduced in order 0 sequentially upwards.
 * @author Gregory Morse
 */
public class A279266 extends ArraySelector {

  /** Construct the sequence. */
  public A279266() {
    super(1, new ColorOrbitNeighborArray(2, Directions.VERTICAL, true, 1), 1, n -> new int[] {n, 6});
  }
}
