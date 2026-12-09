package irvine.oeis.a222;

import irvine.oeis.ColorOrbitNeighborArray;
import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.triangle.ArraySelector;

/**
 * A222271 Number of nX3 0..3 arrays with exactly floor(nX3/2) elements unequal to at least one horizontal or vertical neighbor, with new values introduced in row major 0..3 order.
 * @author Gregory Morse
 */
public class A222271 extends ArraySelector {

  /** Construct the sequence. */
  public A222271() {
    super(1, new ColorOrbitNeighborArray(4, Directions.VERTICAL, false, true), 1, n -> new int[] {n, 3});
  }
}
