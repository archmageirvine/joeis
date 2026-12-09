package irvine.oeis.a222;

import irvine.oeis.ColorOrbitNeighborArray;
import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.triangle.ArraySelector;

/**
 * A222327 Number of nX7 0..1 arrays with exactly floor(nX7/2) elements unequal to at least one king-move neighbor, with new values introduced in row major 0..1 order.
 * @author Gregory Morse
 */
public class A222327 extends ArraySelector {

  /** Construct the sequence. */
  public A222327() {
    super(1, new ColorOrbitNeighborArray(2, Directions.KING, false, true), 1, n -> new int[] {n, 7});
  }
}
