package irvine.oeis.a240;

import irvine.oeis.ColorOrbitNeighborArray;
import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.triangle.ArraySelector;

/**
 * A240482 Number of nX6 0..1 arrays with no element equal to more than two horizontal or vertical neighbors, with new values 0..1 introduced in row major order.
 * @author Gregory Morse
 */
public class A240482 extends ArraySelector {

  /** Construct the sequence. */
  public A240482() {
    super(1, new ColorOrbitNeighborArray(1, 1, 2, Directions.VERTICAL, true, 0, 2), 1, n -> new int[] {n, 6});
  }
}
