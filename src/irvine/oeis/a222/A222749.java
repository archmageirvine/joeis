package irvine.oeis.a222;

import irvine.oeis.ColorOrbitNeighborArray;
import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.triangle.ArraySelector;

/**
 * A222749 Number of 2Xn 0..3 arrays with exactly floor(2Xn/2) elements equal to at least one horizontal or antidiagonal neighbor, with new values introduced in row major 0..3 order.
 * @author Gregory Morse
 */
public class A222749 extends ArraySelector {

  /** Construct the sequence. */
  public A222749() {
    super(1, new ColorOrbitNeighborArray(4, Directions.HORIZONTAL_ANTIDIAGONAL, true, true), 1, n -> new int[] {2, n});
  }
}
