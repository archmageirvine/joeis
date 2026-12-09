package irvine.oeis.a222;

import irvine.oeis.ColorOrbitNeighborArray;
import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.triangle.ArraySelector;

/**
 * A222521 Number of nX7 0..3 arrays with exactly floor(nX7/2) elements unequal to at least one king-move neighbor, with new values introduced in row major 0..3 order.
 * @author Gregory Morse
 */
public class A222521 extends ArraySelector {

  /** Construct the sequence. */
  public A222521() {
    super(1, new ColorOrbitNeighborArray(4, Directions.KING, false, true), 1, n -> new int[] {n, 7});
  }
}
