package irvine.oeis.a222;

import irvine.oeis.ColorOrbitNeighborArray;
import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.triangle.ArraySelector;

/**
 * A222399 Number of nX5 0..2 arrays with exactly floor(nX5/2) elements unequal to at least one king-move neighbor, with new values introduced in row major 0..2 order.
 * @author Gregory Morse
 */
public class A222399 extends ArraySelector {

  /** Construct the sequence. */
  public A222399() {
    super(1, new ColorOrbitNeighborArray(3, Directions.KING, false, true), 1, n -> new int[] {n, 5});
  }
}
