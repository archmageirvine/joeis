package irvine.oeis.a223;

import irvine.oeis.ColorOrbitNeighborArray;
import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.triangle.ArraySelector;

/**
 * A223472 Number of nX6 0..2 arrays with no more than floor(nX6/2) elements equal to at least one king-move neighbor, with new values introduced in row major 0..2 order.
 * @author Gregory Morse
 */
public class A223472 extends ArraySelector {

  /** Construct the sequence. */
  public A223472() {
    super(1, new ColorOrbitNeighborArray(3, Directions.KING, true, false), 1, n -> new int[] {n, 6});
  }
}
