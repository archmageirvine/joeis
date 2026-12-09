package irvine.oeis.a281;

import irvine.oeis.ColorOrbitNeighborArray;
import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.triangle.ArraySelector;

/**
 * A281934 Number of nX6 0..1 arrays with no element equal to more than four of its king-move neighbors, with the exception of exactly two elements, and with new values introduced in order 0 sequentially upwards.
 * @author Gregory Morse
 */
public class A281934 extends ArraySelector {

  /** Construct the sequence. */
  public A281934() {
    super(1, new ColorOrbitNeighborArray(1, 1, 2, Directions.KING, true, 2, 4), 1, n -> new int[] {n, 6});
  }
}
