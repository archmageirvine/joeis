package irvine.oeis.a281;

import irvine.oeis.ColorOrbitNeighborArray;
import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.triangle.ArraySelector;

/**
 * A281162 Number of n X 5 0..1 arrays with no element equal to more than three of its king-move neighbors, with the exception of exactly two elements, and with new values introduced in order 0 sequentially upwards.
 * @author Gregory Morse
 */
public class A281162 extends ArraySelector {

  /** Construct the sequence. */
  public A281162() {
    super(1, new ColorOrbitNeighborArray(1, 1, 2, Directions.KING, true, 2, 3), 1, n -> new int[] {n, 5});
  }
}
