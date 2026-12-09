package irvine.oeis.a222;

import irvine.oeis.ColorOrbitNeighborArray;
import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.triangle.ArraySelector;

/**
 * A222886 Number of nX3 0..2 arrays with exactly floor(nX3/2) elements equal to at least one horizontal or vertical neighbor, with new values introduced in row major 0..2 order.
 * @author Gregory Morse
 */
public class A222886 extends ArraySelector {

  /** Construct the sequence. */
  public A222886() {
    super(1, new ColorOrbitNeighborArray(3, Directions.VERTICAL, true, true), 1, n -> new int[] {n, 3});
  }
}
