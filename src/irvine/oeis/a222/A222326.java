package irvine.oeis.a222;

import irvine.oeis.ColorOrbitNeighborArray;
import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.triangle.ArraySelector;

/**
 * A222326 Number of nX6 0..1 arrays with exactly floor(nX6/2) elements unequal to at least one king-move neighbor, with new values introduced in row major 0..1 order.
 * @author Gregory Morse
 */
public class A222326 extends ArraySelector {

  /** Construct the sequence. */
  public A222326() {
    super(1, new ColorOrbitNeighborArray(2, Directions.KING, false, true), 1, n -> new int[] {n, 6});
  }
}
