package irvine.oeis.a280;

import irvine.oeis.ColorOrbitNeighborArray;
import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.triangle.ArraySelector;

/**
 * A280232 Number of nX7 0..1 arrays with no element unequal to a strict majority of its king-move neighbors, with the exception of exactly one element, and with new values introduced in order 0 sequentially upwards.
 * @author Gregory Morse
 */
public class A280232 extends ArraySelector {

  /** Construct the sequence. */
  public A280232() {
    super(1, new ColorOrbitNeighborArray(2, Directions.KING, false, 1), 1, n -> new int[] {n, 7});
  }
}
