package irvine.oeis.a280;

import irvine.oeis.ColorOrbitNeighborArray;
import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.triangle.ArraySelector;

/**
 * A280281 Number of nX4 0..2 arrays with no element equal to more than one of its horizontal and vertical neighbors, with the exception of exactly one element, and with new values introduced in order 0 sequentially upwards.
 * @author Gregory Morse
 */
public class A280281 extends ArraySelector {

  /** Construct the sequence. */
  public A280281() {
    super(1, new ColorOrbitNeighborArray(1, 1, 3, Directions.VERTICAL, true, 1, 1), 1, n -> new int[] {n, 4});
  }
}
