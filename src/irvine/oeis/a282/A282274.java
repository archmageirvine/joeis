package irvine.oeis.a282;

import irvine.oeis.ColorOrbitNeighborArray;
import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.triangle.ArraySelector;

/**
 * A282274 Number of n X 6 0..2 arrays with no element equal to more than four of its king-move neighbors and with new values introduced in order 0 sequentially upwards.
 * @author Gregory Morse
 */
public class A282274 extends ArraySelector {

  /** Construct the sequence. */
  public A282274() {
    super(1, new ColorOrbitNeighborArray(1, 1, 3, Directions.KING, true, 0, 4), 1, n -> new int[] {n, 6});
  }
}
