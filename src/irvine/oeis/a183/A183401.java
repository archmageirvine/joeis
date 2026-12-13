package irvine.oeis.a183;

import irvine.oeis.ColorOrbitNeighborArray;
import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.triangle.ArraySelector;

/**
 * A183401
 * @author Gregory Morse
 */
public class A183401 extends ArraySelector {

  /** Construct the sequence. */
  public A183401() {
    super(1, new ColorOrbitNeighborArray(2, Directions.BOTH_DIAGONALS, true, 0), 1, n -> new int[] {n, 5});
  }
}
