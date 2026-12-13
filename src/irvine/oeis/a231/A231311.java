package irvine.oeis.a231;

import irvine.oeis.ColorOrbitNeighborArray;
import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.triangle.ArraySelector;

/**
 * A231311 Number of (n+1)X(2+1) 0..2 arrays with no element equal to a strict majority of its horizontal, vertical, diagonal and diagonal neighbors, with values 0..2 introduced in row major order.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A231311 extends ArraySelector {

  /** Construct the sequence. */
  public A231311() {
    super(1, new ColorOrbitNeighborArray(3, Directions.KING, true, 0), 1, n -> new int[] {n + 1, 3});
  }
}
