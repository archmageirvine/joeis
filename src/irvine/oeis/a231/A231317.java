package irvine.oeis.a231;

import irvine.oeis.ColorOrbitNeighborArray;
import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.triangle.ArraySelector;

/**
 * A231317
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A231317 extends ArraySelector {

  /** Construct the sequence. */
  public A231317() {
    super(1, new ColorOrbitNeighborArray(3, Directions.BOTH_DIAGONALS, true, 0), 1, n -> new int[] {n + 1, 2});
  }
}
