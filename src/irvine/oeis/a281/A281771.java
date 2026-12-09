package irvine.oeis.a281;

import irvine.oeis.ColorOrbitNeighborArray;
import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.triangle.ArraySelector;

/**
 * A281771 Number of 7Xn 0..1 arrays with no element unequal to a strict majority of its horizontal, diagonal and antidiagonal neighbors, with the exception of exactly one element, and with new values introduced in order 0 sequentially upwards.
 * @author Gregory Morse
 */
public class A281771 extends ArraySelector {

  /** Construct the sequence. */
  public A281771() {
    super(1, new ColorOrbitNeighborArray(2, Directions.DIAGONAL_ANTIDIAGONAL, false, 1), 1, n -> new int[] {7, n});
  }
}
