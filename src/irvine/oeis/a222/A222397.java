package irvine.oeis.a222;

import irvine.oeis.ColorOrbitNeighborArray;
import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.triangle.ArraySelector;

/**
 * A222397 Number of nX3 0..2 arrays with exactly floor(nX3/2) elements unequal to at least one king-move neighbor, with new values introduced in row major 0..2 order.
 * @author Gregory Morse
 */
public class A222397 extends ArraySelector {

  /** Construct the sequence. */
  public A222397() {
    super(1, new ColorOrbitNeighborArray(3, Directions.KING, false, true), 1, n -> new int[] {n, 3});
  }
}
