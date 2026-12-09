package irvine.oeis.a280;

import irvine.oeis.ColorOrbitNeighborArray;
import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.triangle.ArraySelector;

/**
 * A280958 Number of n X 5 0..2 arrays with no element equal to more than one of its horizontal, vertical and antidiagonal neighbors and with new values introduced in order 0 sequentially upwards.
 * @author Gregory Morse
 */
public class A280958 extends ArraySelector {

  /** Construct the sequence. */
  public A280958() {
    super(1, new ColorOrbitNeighborArray(1, 1, 3, Directions.VERTICAL_ANTIDIAGONAL, true, 0, 1), 1, n -> new int[] {n, 5});
  }
}
