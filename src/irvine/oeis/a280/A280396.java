package irvine.oeis.a280;

import irvine.oeis.ColorOrbitNeighborArray;
import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.triangle.ArraySelector;

/**
 * A280396 Number of n X 6 0..2 arrays with no element unequal to a strict majority of its horizontal and antidiagonal neighbors, with the exception of exactly one element, and with new values introduced in order 0 sequentially upwards.
 * @author Gregory Morse
 */
public class A280396 extends ArraySelector {

  /** Construct the sequence. */
  public A280396() {
    super(1, new ColorOrbitNeighborArray(3, Directions.HORIZONTAL_ANTIDIAGONAL, false, 1), 1, n -> new int[] {n, 6});
  }
}
