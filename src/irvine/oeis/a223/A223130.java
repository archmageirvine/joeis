package irvine.oeis.a223;

import irvine.oeis.ColorOrbitNeighborArray;
import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.triangle.ArraySelector;

/**
 * A223130 Number of 5Xn 0..2 arrays with no more than floor(5Xn/2) elements equal to at least one horizontal or antidiagonal neighbor, with new values introduced in row major 0..2 order.
 * @author Gregory Morse
 */
public class A223130 extends ArraySelector {

  /** Construct the sequence. */
  public A223130() {
    super(1, new ColorOrbitNeighborArray(3, Directions.HORIZONTAL_ANTIDIAGONAL, true, false), 1, n -> new int[] {5, n});
  }
}
