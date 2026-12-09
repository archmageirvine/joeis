package irvine.oeis.a282;

import irvine.oeis.ColorOrbitNeighborArray;
import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.triangle.ArraySelector;

/**
 * A282273 Number of nX5 0..2 arrays with no element equal to more than four of its king-move neighbors and with new values introduced in order 0 sequentially upwards.
 * @author Gregory Morse
 */
public class A282273 extends ArraySelector {

  /** Construct the sequence. */
  public A282273() {
    super(1, new ColorOrbitNeighborArray(1, 1, 3, Directions.KING, true, 0, 4), 1, n -> new int[] {n, 5});
  }
}
