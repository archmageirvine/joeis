package irvine.oeis.a222;

import irvine.oeis.ColorOrbitNeighborArray;
import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.triangle.ArraySelector;

/**
 * A222884 Number of nX1 0..2 arrays with exactly floor(nX1/2) elements equal to at least one horizontal or vertical neighbor, with new values introduced in row major 0..2 order.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A222884 extends ArraySelector {

  /** Construct the sequence. */
  public A222884() {
    super(1, new ColorOrbitNeighborArray(3, Directions.VERTICAL, true, true), 1, n -> new int[] {n, 1});
  }
}
