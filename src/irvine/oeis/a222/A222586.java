package irvine.oeis.a222;

import irvine.oeis.ColorOrbitNeighborArray;
import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.triangle.ArraySelector;

/**
 * A222586 Number of n X 6 0..2 arrays with no more than floor(nX6/2) elements unequal to at least one horizontal or vertical neighbor, with new values introduced in row major 0..2 order.
 * @author Gregory Morse
 */
public class A222586 extends ArraySelector {

  /** Construct the sequence. */
  public A222586() {
    super(1, new ColorOrbitNeighborArray(3, Directions.VERTICAL, false, false), 1, n -> new int[] {n, 6});
  }
}
