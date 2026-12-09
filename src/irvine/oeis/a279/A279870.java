package irvine.oeis.a279;

import irvine.oeis.ColorOrbitNeighborArray;
import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.triangle.ArraySelector;

/**
 * A279870 Number of nX6 0..2 arrays with no element unequal to a strict majority of its horizontal and vertical neighbors, with the exception of exactly two elements, and with new values introduced in order 0 sequentially upwards.
 * @author Gregory Morse
 */
public class A279870 extends ArraySelector {

  /** Construct the sequence. */
  public A279870() {
    super(1, new ColorOrbitNeighborArray(3, Directions.VERTICAL, false, 2), 1, n -> new int[] {n, 6});
  }
}
