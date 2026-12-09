package irvine.oeis.a222;

import irvine.oeis.ColorOrbitNeighborArray;
import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.triangle.ArraySelector;

/**
 * A222788 Number of nX2 0..3 arrays with exactly floor(nX2/2) elements unequal to at least one horizontal or antidiagonal neighbor, with new values introduced in row major 0..3 order.
 * @author Gregory Morse
 */
public class A222788 extends ArraySelector {

  /** Construct the sequence. */
  public A222788() {
    super(1, new ColorOrbitNeighborArray(4, Directions.HORIZONTAL_ANTIDIAGONAL, false, true), 1, n -> new int[] {n, 2});
  }
}
