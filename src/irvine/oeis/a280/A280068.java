package irvine.oeis.a280;

import irvine.oeis.ColorOrbitNeighborArray;
import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.triangle.ArraySelector;

/**
 * A280068 Number of nX7 0..1 arrays with no element unequal to a strict majority of its horizontal, vertical and antidiagonal neighbors and with new values introduced in order 0 sequentially upwards.
 * @author Gregory Morse
 */
public class A280068 extends ArraySelector {

  /** Construct the sequence. */
  public A280068() {
    super(1, new ColorOrbitNeighborArray(2, Directions.VERTICAL_ANTIDIAGONAL, false, 0), 1, n -> new int[] {n, 7});
  }
}
