package irvine.oeis.a231;

import irvine.oeis.ColorOrbitNeighborArray;
import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.triangle.ArraySelector;

/**
 * A231314
 * @author Gregory Morse
 */
public class A231314 extends ArraySelector {

  /** Construct the sequence. */
  public A231314() {
    super(1, new ColorOrbitNeighborArray(3, Directions.KING, true, 0), 1, n -> new int[] {n + 1, 6});
  }
}
