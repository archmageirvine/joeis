package irvine.oeis.a222;

import irvine.oeis.ColorOrbitNeighborArray;
import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.triangle.ArraySelector;

/**
 * A222398 Number of nX4 0..2 arrays with exactly floor(nX4/2) elements unequal to at least one king-move neighbor, with new values introduced in row major 0..2 order.
 * @author Gregory Morse
 */
public class A222398 extends ArraySelector {

  /** Construct the sequence. */
  public A222398() {
    super(1, new ColorOrbitNeighborArray(3, Directions.KING, false, true), 1, n -> new int[] {n, 4});
  }
}
