package irvine.oeis.a223;

import irvine.oeis.ColorOrbitNeighborArray;
import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.triangle.ArraySelector;

/**
 * A223006 Number of nX2 0..1 arrays with no more than floor(nX2/2) elements unequal to at least one horizontal or antidiagonal neighbor, with new values introduced in row major 0..1 order.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A223006 extends ArraySelector {

  /** Construct the sequence. */
  public A223006() {
    super(1, new ColorOrbitNeighborArray(2, Directions.HORIZONTAL_ANTIDIAGONAL, false, false), 1, n -> new int[] {n, 2});
  }
}
