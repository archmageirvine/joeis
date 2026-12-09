package irvine.oeis.a222;

import irvine.oeis.ColorOrbitNeighborArray;
import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.triangle.ArraySelector;

/**
 * A222517 Number of nX3 0..3 arrays with exactly floor(nX3/2) elements unequal to at least one king-move neighbor, with new values introduced in row major 0..3 order.
 * @author Gregory Morse
 */
public class A222517 extends ArraySelector {

  /** Construct the sequence. */
  public A222517() {
    super(1, new ColorOrbitNeighborArray(4, Directions.KING, false, true), 1, n -> new int[] {n, 3});
  }
}
