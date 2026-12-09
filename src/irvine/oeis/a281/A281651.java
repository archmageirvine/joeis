package irvine.oeis.a281;

import irvine.oeis.ColorOrbitNeighborArray;
import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.triangle.ArraySelector;

/**
 * A281651 Number of nX5 0..2 arrays with no element equal to more than one of its horizontal, diagonal or antidiagonal neighbors, with the exception of exactly one element, and with new values introduced in order 0 sequentially upwards.
 * @author Gregory Morse
 */
public class A281651 extends ArraySelector {

  /** Construct the sequence. */
  public A281651() {
    super(1, new ColorOrbitNeighborArray(1, 1, 3, Directions.DIAGONAL_ANTIDIAGONAL, true, 1, 1), 1, n -> new int[] {n, 5});
  }
}
