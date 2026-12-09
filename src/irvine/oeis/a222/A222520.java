package irvine.oeis.a222;

import irvine.oeis.ColorOrbitNeighborArray;
import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.triangle.ArraySelector;

/**
 * A222520 Number of nX6 0..3 arrays with exactly floor(nX6/2) elements unequal to at least one king-move neighbor, with new values introduced in row major 0..3 order.
 * @author Gregory Morse
 */
public class A222520 extends ArraySelector {

  /** Construct the sequence. */
  public A222520() {
    super(1, new ColorOrbitNeighborArray(4, Directions.KING, false, true), 1, n -> new int[] {n, 6});
  }
}
