package irvine.oeis.a231;

import irvine.oeis.ColorOrbitNeighborArray;
import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.triangle.ArraySelector;

/**
 * A231316
 * @author Gregory Morse
 */
public class A231316 extends ArraySelector {

  /** Construct the sequence. */
  public A231316() {
    super(1, new ColorOrbitNeighborArray(3, Directions.BOTH_DIAGONALS, true, 0), 1, n -> new int[] {n + 1, n + 1});
  }
}
