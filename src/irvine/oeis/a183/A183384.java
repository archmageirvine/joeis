package irvine.oeis.a183;

import irvine.oeis.ColorOrbitNeighborArray;
import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.triangle.ArraySelector;

/**
 * A183384
 * @author Gregory Morse
 */
public class A183384 extends ArraySelector {

  /** Construct the sequence. */
  public A183384() {
    super(1, new ColorOrbitNeighborArray(2, Directions.KING, true, 0), 1, n -> new int[] {n, 5});
  }
}
