package irvine.oeis.a222;

import irvine.oeis.ColorOrbitNeighborArray;
import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.triangle.ArraySelector;

/**
 * A222353 Number of nX1 0..1 arrays with no more than floor(nX1/2) elements unequal to at least one king-move neighbor, with new values introduced in row major 0..1 order.
 * @author Gregory Morse
 */
public class A222353 extends ArraySelector {

  /** Construct the sequence. */
  public A222353() {
    super(1, new ColorOrbitNeighborArray(2, Directions.KING, false, false), 1, n -> new int[] {n, 1});
  }
}
