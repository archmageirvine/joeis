package irvine.oeis.a222;

import irvine.oeis.ColorOrbitNeighborArray;
import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.triangle.ArraySelector;

/**
 * A222372 Number of nX1 0..3 arrays with no more than floor(nX1/2) elements unequal to at least one horizontal or vertical neighbor, with new values introduced in row major 0..3 order.
 * @author Gregory Morse
 */
public class A222372 extends ArraySelector {

  /** Construct the sequence. */
  public A222372() {
    super(1, new ColorOrbitNeighborArray(4, Directions.VERTICAL, false, false), 1, n -> new int[] {n, 1});
  }
}
