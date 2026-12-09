package irvine.oeis.a222;

import irvine.oeis.ColorOrbitNeighborArray;
import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.triangle.ArraySelector;

/**
 * A222394 Number of n X n 0..2 arrays with exactly floor(n X n/2) elements unequal to at least one king-move neighbor, with new values introduced in row major 0..2 order.
 * @author Gregory Morse
 */
public class A222394 extends ArraySelector {

  /** Construct the sequence. */
  public A222394() {
    super(1, new ColorOrbitNeighborArray(3, Directions.KING, false, true), 1, n -> new int[] {n, n});
  }
}
