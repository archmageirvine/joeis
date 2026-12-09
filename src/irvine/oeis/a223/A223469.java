package irvine.oeis.a223;

import irvine.oeis.ColorOrbitNeighborArray;
import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.triangle.ArraySelector;

/**
 * A223469 Number of nX3 0..2 arrays with no more than floor(nX3/2) elements equal to at least one king-move neighbor, with new values introduced in row major 0..2 order.
 * @author Gregory Morse
 */
public class A223469 extends ArraySelector {

  /** Construct the sequence. */
  public A223469() {
    super(1, new ColorOrbitNeighborArray(3, Directions.KING, true, false), 1, n -> new int[] {n, 3});
  }
}
