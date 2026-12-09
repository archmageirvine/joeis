package irvine.oeis.a279;

import irvine.oeis.ColorOrbitNeighborArray;
import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.triangle.ArraySelector;

/**
 * A279493 Number of nX7 0..1 arrays with no element equal to a strict majority of its horizontal, vertical and antidiagonal neighbors, with the exception of exactly two elements, and with new values introduced in order 0 sequentially upwards.
 * @author Gregory Morse
 */
public class A279493 extends ArraySelector {

  /** Construct the sequence. */
  public A279493() {
    super(1, new ColorOrbitNeighborArray(2, Directions.VERTICAL_ANTIDIAGONAL, true, 2), 1, n -> new int[] {n, 7});
  }
}
