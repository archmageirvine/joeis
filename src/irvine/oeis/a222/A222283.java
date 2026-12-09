package irvine.oeis.a222;

import irvine.oeis.ColorOrbitNeighborArray;
import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.triangle.ArraySelector;

/**
 * A222283 Number of nX1 0..1 arrays with exactly floor(nX1/2) elements unequal to at least one horizontal or vertical neighbor, with new values introduced in row major 0..1 order.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A222283 extends ArraySelector {

  /** Construct the sequence. */
  public A222283() {
    super(1, new ColorOrbitNeighborArray(2, Directions.VERTICAL, false, true), 1, n -> new int[] {n, 1});
  }
}
