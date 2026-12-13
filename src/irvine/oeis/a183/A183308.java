package irvine.oeis.a183;

import irvine.oeis.ColorOrbitNeighborArray;
import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.triangle.ArraySelector;

/**
 * A183308 Half the number of nX7 binary arrays with no element equal to a strict majority of its horizontal and vertical neighbors.
 * @author Gregory Morse
 */
public class A183308 extends ArraySelector {

  /** Construct the sequence. */
  public A183308() {
    super(1, new ColorOrbitNeighborArray(2, Directions.VERTICAL, true, 0), 1, n -> new int[] {n, 7});
  }
}
