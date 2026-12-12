package irvine.oeis.a231;

import irvine.oeis.ColorOrbitNeighborArray;
import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.triangle.ArraySelector;

/**
 * A231310
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A231310 extends ArraySelector {

  /** Construct the sequence. */
  public A231310() {
    super(1, new ColorOrbitNeighborArray(3, Directions.KING, true, 0), 1, n -> new int[] {n + 1, 2});
  }
}
