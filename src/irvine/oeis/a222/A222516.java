package irvine.oeis.a222;

import irvine.oeis.ColorOrbitNeighborArray;
import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.triangle.ArraySelector;

/**
 * A222516 Number of nX2 0..3 arrays with exactly floor(nX2/2) elements unequal to at least one king-move neighbor, with new values introduced in row major 0..3 order.
 * @author Gregory Morse
 */
public class A222516 extends ArraySelector {

  /** Construct the sequence. */
  public A222516() {
    super(1, new ColorOrbitNeighborArray(4, Directions.KING, false, true), 1, n -> new int[] {n, 2});
  }
}
