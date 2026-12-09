package irvine.oeis.a280;

import irvine.oeis.ColorOrbitNeighborArray;
import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.triangle.ArraySelector;

/**
 * A280906 Number of 5Xn 0..2 arrays with no element equal to more than one of its horizontal and antidiagonal neighbors, with the exception of exactly two elements, and with new values introduced in order 0 sequentially upwards.
 * @author Gregory Morse
 */
public class A280906 extends ArraySelector {

  /** Construct the sequence. */
  public A280906() {
    super(1, new ColorOrbitNeighborArray(1, 1, 3, Directions.HORIZONTAL_ANTIDIAGONAL, true, 2, 1), 1, n -> new int[] {5, n});
  }
}
