package irvine.oeis.a222;

import irvine.oeis.ColorOrbitNeighborArray;
import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.triangle.ArraySelector;

/**
 * A222702 Number of nX7 0..1 arrays with no more than floor(nX7/2) elements unequal to at least one horizontal or vertical neighbor, with new values introduced in row major 0..1 order.
 * @author Gregory Morse
 */
public class A222702 extends ArraySelector {

  /** Construct the sequence. */
  public A222702() {
    super(1, new ColorOrbitNeighborArray(2, Directions.VERTICAL, false, false), 1, n -> new int[] {n, 7});
  }
}
