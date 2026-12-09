package irvine.oeis.a223;

import irvine.oeis.ColorOrbitNeighborArray;
import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.triangle.ArraySelector;

/**
 * A223054 Number of 3Xn 0..3 arrays with exactly floor(3Xn/2) elements equal to at least one horizontal, diagonal or antidiagonal neighbor, with new values introduced in row major 0..3 order.
 * @author Gregory Morse
 */
public class A223054 extends ArraySelector {

  /** Construct the sequence. */
  public A223054() {
    super(1, new ColorOrbitNeighborArray(4, Directions.DIAGONAL_ANTIDIAGONAL, true, true), 1, n -> new int[] {3, n});
  }
}
