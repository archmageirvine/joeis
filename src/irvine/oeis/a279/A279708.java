package irvine.oeis.a279;

import irvine.oeis.ColorOrbitNeighborArray;
import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.triangle.ArraySelector;

/**
 * A279708 Number of nX7 0..1 arrays with no element equal to a strict majority of its horizontal and antidiagonal neighbors and with new values introduced in order 0 sequentially upwards.
 * @author Gregory Morse
 */
public class A279708 extends ArraySelector {

  /** Construct the sequence. */
  public A279708() {
    super(1, new ColorOrbitNeighborArray(2, Directions.HORIZONTAL_ANTIDIAGONAL, true, 0), 1, n -> new int[] {n, 7});
  }
}
