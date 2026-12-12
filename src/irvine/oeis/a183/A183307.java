package irvine.oeis.a183;

import irvine.oeis.ColorOrbitNeighborArray;
import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.triangle.ArraySelector;

/**
 * A183307
 * @author Gregory Morse
 */
public class A183307 extends ArraySelector {

  /** Construct the sequence. */
  public A183307() {
    super(1, new ColorOrbitNeighborArray(2, Directions.VERTICAL, true, 0), 1, n -> new int[] {n, 6});
  }
}
