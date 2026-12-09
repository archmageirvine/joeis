package irvine.oeis.a222;

import irvine.oeis.ColorOrbitNeighborArray;
import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.triangle.ArraySelector;

/**
 * A222364 Number of nX1 0..2 arrays with no more than floor(nX1/2) elements unequal to at least one king-move neighbor, with new values introduced in row major 0..2 order.
 * @author Gregory Morse
 */
public class A222364 extends ArraySelector {

  /** Construct the sequence. */
  public A222364() {
    super(1, new ColorOrbitNeighborArray(3, Directions.KING, false, false), 1, n -> new int[] {n, 1});
  }
}
