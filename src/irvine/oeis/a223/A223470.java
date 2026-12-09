package irvine.oeis.a223;

import irvine.oeis.ColorOrbitNeighborArray;
import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.triangle.ArraySelector;

/**
 * A223470 Number of nX4 0..2 arrays with no more than floor(nX4/2) elements equal to at least one king-move neighbor, with new values introduced in row major 0..2 order.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A223470 extends ArraySelector {

  /** Construct the sequence. */
  public A223470() {
    super(1, new ColorOrbitNeighborArray(3, Directions.KING, true, false), 1, n -> new int[] {n, 4});
  }
}
