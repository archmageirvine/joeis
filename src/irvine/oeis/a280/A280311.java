package irvine.oeis.a280;

import irvine.oeis.ColorOrbitNeighborArray;
import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.triangle.ArraySelector;

/**
 * A280311 Number of nX4 0..2 arrays with no element equal to more than one of its horizontal and vertical neighbors, with the exception of exactly two elements, and with new values introduced in order 0 sequentially upwards.
 * @author Gregory Morse
 */
public class A280311 extends ArraySelector {

  /** Construct the sequence. */
  public A280311() {
    super(1, new ColorOrbitNeighborArray(1, 1, 3, Directions.VERTICAL, true, 2, 1), 1, n -> new int[] {n, 4});
  }
}
