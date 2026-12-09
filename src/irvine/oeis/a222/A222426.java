package irvine.oeis.a222;

import irvine.oeis.ColorOrbitNeighborArray;
import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.triangle.ArraySelector;

/**
 * A222426 Number of nX3 0..2 arrays with exactly floor(nX3/2) elements unequal to at least one horizontal or vertical neighbor, with new values introduced in row major 0..2 order.
 * @author Gregory Morse
 */
public class A222426 extends ArraySelector {

  /** Construct the sequence. */
  public A222426() {
    super(1, new ColorOrbitNeighborArray(3, Directions.VERTICAL, false, true), 1, n -> new int[] {n, 3});
  }
}
