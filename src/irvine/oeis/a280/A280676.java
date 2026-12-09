package irvine.oeis.a280;

import irvine.oeis.ColorOrbitNeighborArray;
import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.triangle.ArraySelector;

/**
 * A280676 Number of 4Xn 0..2 arrays with no element equal to more than one of its horizontal and antidiagonal neighbors and with new values introduced in order 0 sequentially upwards.
 * @author Gregory Morse
 */
public class A280676 extends ArraySelector {

  /** Construct the sequence. */
  public A280676() {
    super(1, new ColorOrbitNeighborArray(1, 1, 3, Directions.HORIZONTAL_ANTIDIAGONAL, true, 0, 1), 1, n -> new int[] {4, n});
  }
}
