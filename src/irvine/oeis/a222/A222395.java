package irvine.oeis.a222;

import irvine.oeis.ColorOrbitNeighborArray;
import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.triangle.ArraySelector;

/**
 * A222395 Number of nX1 0..2 arrays with exactly floor(nX1/2) elements unequal to at least one king-move neighbor, with new values introduced in row major 0..2 order.
 * @author Gregory Morse
 */
public class A222395 extends ArraySelector {

  /** Construct the sequence. */
  public A222395() {
    super(1, new ColorOrbitNeighborArray(3, Directions.KING, false, true), 1, n -> new int[] {n, 1});
  }
}
