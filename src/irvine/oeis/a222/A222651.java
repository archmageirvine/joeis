package irvine.oeis.a222;

import irvine.oeis.ColorOrbitNeighborArray;
import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.triangle.ArraySelector;

/**
 * A222651 Number of nX2 0..3 arrays with no more than floor(nX2/2) elements equal to at least one king-move neighbor, with new values introduced in row major 0..3 order.
 * @author Gregory Morse
 */
public class A222651 extends ArraySelector {

  /** Construct the sequence. */
  public A222651() {
    super(1, new ColorOrbitNeighborArray(4, Directions.KING, true, false), 1, n -> new int[] {n, 2});
  }
}
