package irvine.oeis.a281;

import irvine.oeis.ColorOrbitNeighborArray;
import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.triangle.ArraySelector;

/**
 * A281537 Number of nX5 0..2 arrays with no element equal to more than one of its king-move neighbors, with the exception of exactly two elements, and with new values introduced in order 0 sequentially upwards.
 * @author Gregory Morse
 */
public class A281537 extends ArraySelector {

  /** Construct the sequence. */
  public A281537() {
    super(1, new ColorOrbitNeighborArray(1, 1, 3, Directions.KING, true, 2, 1), 1, n -> new int[] {n, 5});
  }
}
