package irvine.oeis.a222;

import irvine.oeis.ColorOrbitNeighborArray;
import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.triangle.ArraySelector;

/**
 * A222665 Number of nX7 0..3 arrays with exactly floor(nX7/2) elements unequal to at least one horizontal, vertical or antidiagonal neighbor, with new values introduced in row major 0..3 order.
 * @author Gregory Morse
 */
public class A222665 extends ArraySelector {

  /** Construct the sequence. */
  public A222665() {
    super(1, new ColorOrbitNeighborArray(4, Directions.VERTICAL_ANTIDIAGONAL, false, true), 1, n -> new int[] {n, 7});
  }
}
