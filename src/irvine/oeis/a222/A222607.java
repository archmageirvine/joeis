package irvine.oeis.a222;

import irvine.oeis.ColorOrbitNeighborArray;
import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.triangle.ArraySelector;

/**
 * A222607 Number of nX4 0..3 arrays with exactly floor(nX4/2) elements equal to at least one king-move neighbor, with new values introduced in row major 0..3 order.
 * @author Gregory Morse
 */
public class A222607 extends ArraySelector {

  /** Construct the sequence. */
  public A222607() {
    super(1, new ColorOrbitNeighborArray(4, Directions.KING, true, true), 1, n -> new int[] {n, 4});
  }
}
