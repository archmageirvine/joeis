package irvine.oeis.a222;

import irvine.oeis.ColorOrbitNeighborArray;
import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.triangle.ArraySelector;

/**
 * A222284 Number of nX2 0..1 arrays with exactly floor(nX2/2) elements unequal to at least one horizontal or vertical neighbor, with new values introduced in row major 0..1 order.
 * @author Gregory Morse
 */
public class A222284 extends ArraySelector {

  /** Construct the sequence. */
  public A222284() {
    super(1, new ColorOrbitNeighborArray(2, Directions.VERTICAL, false, true), 1, n -> new int[] {n, 2});
  }
}
