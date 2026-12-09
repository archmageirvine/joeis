package irvine.oeis.a282;

import irvine.oeis.ColorOrbitNeighborArray;
import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.triangle.ArraySelector;

/**
 * A282157 Number of nX4 0..2 arrays with no element unequal to more than four of its king-move neighbors, with the exception of exactly two elements, and with new values introduced in order 0 sequentially upwards.
 * @author Gregory Morse
 */
public class A282157 extends ArraySelector {

  /** Construct the sequence. */
  public A282157() {
    super(1, new ColorOrbitNeighborArray(1, 1, 3, Directions.KING, false, 2, 4), 1, n -> new int[] {n, 4});
  }
}
