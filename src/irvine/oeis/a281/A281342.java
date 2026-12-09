package irvine.oeis.a281;

import irvine.oeis.ColorOrbitNeighborArray;
import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.triangle.ArraySelector;

/**
 * A281342 Number of nX6 0..1 arrays with no element equal to more than three of its king-move neighbors and with new values introduced in order 0 sequentially upwards.
 * @author Gregory Morse
 */
public class A281342 extends ArraySelector {

  /** Construct the sequence. */
  public A281342() {
    super(1, new ColorOrbitNeighborArray(1, 1, 2, Directions.KING, true, 0, 3), 1, n -> new int[] {n, 6});
  }
}
