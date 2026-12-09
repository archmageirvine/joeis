package irvine.oeis.a223;

import irvine.oeis.ColorOrbitNeighborArray;
import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.triangle.ArraySelector;

/**
 * A223015 Number of 4Xn 0..1 arrays with no more than floor(4Xn/2) elements unequal to at least one horizontal or antidiagonal neighbor, with new values introduced in row major 0..1 order.
 * @author Gregory Morse
 */
public class A223015 extends ArraySelector {

  /** Construct the sequence. */
  public A223015() {
    super(1, new ColorOrbitNeighborArray(2, Directions.HORIZONTAL_ANTIDIAGONAL, false, false), 1, n -> new int[] {4, n});
  }
}
