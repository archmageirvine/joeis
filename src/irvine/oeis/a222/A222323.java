package irvine.oeis.a222;

import irvine.oeis.ColorOrbitNeighborArray;
import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.triangle.ArraySelector;

/**
 * A222323 Number of nX3 0..1 arrays with exactly floor(nX3/2) elements unequal to at least one king-move neighbor, with new values introduced in row major 0..1 order.
 * @author Gregory Morse
 */
public class A222323 extends ArraySelector {

  /** Construct the sequence. */
  public A222323() {
    super(1, new ColorOrbitNeighborArray(2, Directions.KING, false, true), 1, n -> new int[] {n, 3});
  }
}
