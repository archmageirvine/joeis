package irvine.oeis.a222;

import irvine.oeis.ColorOrbitNeighborArray;
import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.triangle.ArraySelector;

/**
 * A222645 Number of nX4 0..2 arrays with no more than floor(nX4/2) elements unequal to at least one horizontal, vertical or antidiagonal neighbor, with new values introduced in row major 0..2 order.
 * @author Gregory Morse
 */
public class A222645 extends ArraySelector {

  /** Construct the sequence. */
  public A222645() {
    super(1, new ColorOrbitNeighborArray(3, Directions.VERTICAL_ANTIDIAGONAL, false, false), 1, n -> new int[] {n, 4});
  }
}
