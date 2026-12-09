package irvine.oeis.a223;

import irvine.oeis.ColorOrbitNeighborArray;
import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.triangle.ArraySelector;

/**
 * A223107 Number of 4Xn 0..2 arrays with exactly floor(4Xn/2) elements equal to at least one horizontal or antidiagonal neighbor, with new values introduced in row major 0..2 order.
 * @author Gregory Morse
 */
public class A223107 extends ArraySelector {

  /** Construct the sequence. */
  public A223107() {
    super(1, new ColorOrbitNeighborArray(3, Directions.HORIZONTAL_ANTIDIAGONAL, true, true), 1, n -> new int[] {4, n});
  }
}
