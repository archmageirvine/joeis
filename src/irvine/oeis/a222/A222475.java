package irvine.oeis.a222;

import irvine.oeis.ColorOrbitNeighborArray;
import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.triangle.ArraySelector;

/**
 * A222475 Number of nX4 0..3 arrays with no more than floor(nX4/2) elements unequal to at least one king-move neighbor, with new values introduced in row major 0..3 order.
 * @author Gregory Morse
 */
public class A222475 extends ArraySelector {

  /** Construct the sequence. */
  public A222475() {
    super(1, new ColorOrbitNeighborArray(4, Directions.KING, false, false), 1, n -> new int[] {n, 4});
  }
}
