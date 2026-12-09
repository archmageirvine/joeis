package irvine.oeis.a281;

import irvine.oeis.ColorOrbitNeighborArray;
import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.triangle.ArraySelector;

/**
 * A281329 Number of 4 X n 0..2 arrays with no element equal to more than one of its horizontal and antidiagonal neighbors, with the exception of exactly one element, and with new values introduced in order 0 sequentially upwards.
 * @author Gregory Morse
 */
public class A281329 extends ArraySelector {

  /** Construct the sequence. */
  public A281329() {
    super(1, new ColorOrbitNeighborArray(1, 1, 3, Directions.HORIZONTAL_ANTIDIAGONAL, true, 1, 1), 1, n -> new int[] {4, n});
  }
}
