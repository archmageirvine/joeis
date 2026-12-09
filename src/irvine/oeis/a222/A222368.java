package irvine.oeis.a222;

import irvine.oeis.ColorOrbitNeighborArray;
import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.triangle.ArraySelector;

/**
 * A222368 Number of nX5 0..2 arrays with no more than floor(nX5/2) elements unequal to at least one king-move neighbor, with new values introduced in row major 0..2 order.
 * @author Gregory Morse
 */
public class A222368 extends ArraySelector {

  /** Construct the sequence. */
  public A222368() {
    super(1, new ColorOrbitNeighborArray(3, Directions.KING, false, false), 1, n -> new int[] {n, 5});
  }
}
