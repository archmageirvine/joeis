package irvine.oeis.a281;

import irvine.oeis.ColorOrbitNeighborArray;
import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.triangle.ArraySelector;

/**
 * A281032 Number of nX6 0..1 arrays with no element equal to more than three of its king-move neighbors, with the exception of exactly one element, and with new values introduced in order 0 sequentially upwards.
 * @author Gregory Morse
 */
public class A281032 extends ArraySelector {

  /** Construct the sequence. */
  public A281032() {
    super(1, new ColorOrbitNeighborArray(1, 1, 2, Directions.KING, true, 1, 3), 1, n -> new int[] {n, 6});
  }
}
