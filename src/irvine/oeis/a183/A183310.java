package irvine.oeis.a183;

import irvine.oeis.ColorOrbitNeighborArray;
import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.triangle.ArraySelector;

/**
 * A183310
 * @author Gregory Morse
 */
public class A183310 extends ArraySelector {

  /** Construct the sequence. */
  public A183310() {
    super(1, new ColorOrbitNeighborArray(2, Directions.VERTICAL, true, 0), 1, n -> new int[] {n, 9});
  }
}
