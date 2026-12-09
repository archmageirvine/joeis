package irvine.oeis.a222;

import irvine.oeis.ColorOrbitNeighborArray;
import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.triangle.ArraySelector;

/**
 * A222604 Number of nX1 0..3 arrays with exactly floor(nX1/2) elements equal to at least one king-move neighbor, with new values introduced in row major 0..3 order.
 * @author Gregory Morse
 */
public class A222604 extends ArraySelector {

  /** Construct the sequence. */
  public A222604() {
    super(1, new ColorOrbitNeighborArray(4, Directions.KING, true, true), 1, n -> new int[] {n, 1});
  }
}
