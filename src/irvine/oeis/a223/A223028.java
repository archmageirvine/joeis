package irvine.oeis.a223;

import irvine.oeis.ColorOrbitNeighborArray;
import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.triangle.ArraySelector;

/**
 * A223028 Number of nX2 0..2 arrays with exactly floor(nX2/2) elements equal to at least one king-move neighbor, with new values introduced in row major 0..2 order.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A223028 extends ArraySelector {

  /** Construct the sequence. */
  public A223028() {
    super(1, new ColorOrbitNeighborArray(3, Directions.KING, true, true), 1, n -> new int[] {n, 2});
  }
}
