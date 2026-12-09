package irvine.oeis.a222;

import irvine.oeis.ColorOrbitNeighborArray;
import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.triangle.ArraySelector;

/**
 * A222841 Number of n X 4 0..3 arrays with no more than floor(n X 4/2) elements equal to at least one horizontal or vertical neighbor, with new values introduced in row major 0..3 order.
 * @author Gregory Morse
 */
public class A222841 extends ArraySelector {

  /** Construct the sequence. */
  public A222841() {
    super(1, new ColorOrbitNeighborArray(4, Directions.VERTICAL, true, false), 1, n -> new int[] {n, 4});
  }
}
