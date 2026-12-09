package irvine.oeis.a222;

import irvine.oeis.ColorOrbitNeighborArray;
import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.triangle.ArraySelector;

/**
 * A222770 Number of 2Xn 0..1 arrays with exactly floor(2Xn/2) elements unequal to at least one horizontal or antidiagonal neighbor, with new values introduced in row major 0..1 order.
 * @author Gregory Morse
 */
public class A222770 extends ArraySelector {

  /** Construct the sequence. */
  public A222770() {
    super(1, new ColorOrbitNeighborArray(2, Directions.HORIZONTAL_ANTIDIAGONAL, false, true), 1, n -> new int[] {2, n});
  }
}
