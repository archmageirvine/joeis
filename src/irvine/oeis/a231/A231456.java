package irvine.oeis.a231;

import irvine.oeis.ColorOrbitNeighborArray;
import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.triangle.ArraySelector;

/**
 * A231456
 * @author Gregory Morse
 */
public class A231456 extends ArraySelector {

  /** Construct the sequence. */
  public A231456() {
    super(1, new ColorOrbitNeighborArray(4, Directions.HORIZONTAL_ANTIDIAGONAL, false, 0), 1, n -> new int[] {7, n + 1});
  }
}
