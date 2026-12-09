package irvine.oeis.a222;

import irvine.oeis.ColorOrbitNeighborArray;
import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.triangle.ArraySelector;

/**
 * A222473 Number of nX2 0..3 arrays with no more than floor(nX2/2) elements unequal to at least one king-move neighbor, with new values introduced in row major 0..3 order.
 * @author Gregory Morse
 */
public class A222473 extends ArraySelector {

  /** Construct the sequence. */
  public A222473() {
    super(1, new ColorOrbitNeighborArray(4, Directions.KING, false, false), 1, n -> new int[] {n, 2});
  }
}
