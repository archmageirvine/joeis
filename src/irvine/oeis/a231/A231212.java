package irvine.oeis.a231;

import irvine.oeis.ColorOrbitNeighborArray;
import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.triangle.ArraySelector;

/**
 * A231212 Number of (n+1)X(n+1) 0..2 arrays with no element unequal to a strict majority of its horizontal and vertical neighbors, with values 0..2 introduced in row major order.
 * @author Gregory Morse
 */
public class A231212 extends ArraySelector {

  /** Construct the sequence. */
  public A231212() {
    super(1, new ColorOrbitNeighborArray(3, Directions.VERTICAL, false, 0), 1, n -> new int[] {n + 1, n + 1});
  }
}
