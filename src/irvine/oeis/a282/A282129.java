package irvine.oeis.a282;

import irvine.oeis.ColorOrbitNeighborArray;
import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.triangle.ArraySelector;

/**
 * A282129 Number of nX6 0..2 arrays with no element unequal to more than four of its king-move neighbors, with the exception of exactly one element, and with new values introduced in order 0 sequentially upwards.
 * @author Gregory Morse
 */
public class A282129 extends ArraySelector {

  /** Construct the sequence. */
  public A282129() {
    super(1, new ColorOrbitNeighborArray(1, 1, 3, Directions.KING, false, 1, 4), 1, n -> new int[] {n, 6});
  }
}
