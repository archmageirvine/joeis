package irvine.oeis.a231;

import irvine.oeis.ColorOrbitNeighborArray;
import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.triangle.ArraySelector;

/**
 * A231456 Number of (6+1)X(n+1) 0..3 arrays with no element unequal to a strict majority of its horizontal and antidiagonal neighbors, with values 0..3 introduced in row major order.
 * @author Gregory Morse
 */
public class A231456 extends ArraySelector {

  /** Construct the sequence. */
  public A231456() {
    super(1, new ColorOrbitNeighborArray(4, Directions.HORIZONTAL_ANTIDIAGONAL, false, 0), 1, n -> new int[] {7, n + 1});
  }
}
