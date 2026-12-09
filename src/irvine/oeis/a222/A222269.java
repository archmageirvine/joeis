package irvine.oeis.a222;

import irvine.oeis.ColorOrbitNeighborArray;
import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.triangle.ArraySelector;

/**
 * A222269 Number of nX1 0..3 arrays with exactly floor(nX1/2) elements unequal to at least one horizontal or vertical neighbor, with new values introduced in row major 0..3 order.
 * @author Gregory Morse
 */
public class A222269 extends ArraySelector {

  /** Construct the sequence. */
  public A222269() {
    super(1, new ColorOrbitNeighborArray(4, Directions.VERTICAL, false, true), 1, n -> new int[] {n, 1});
  }
}
