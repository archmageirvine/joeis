package irvine.oeis.a231;

import irvine.oeis.ColorOrbitNeighborArray;
import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.triangle.ArraySelector;

/**
 * A231317 Number of (n+1) X (1+1) 0..2 arrays with no element equal to a strict majority of its diagonal and antidiagonal neighbors, with values 0..2 introduced in row major order.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A231317 extends ArraySelector {

  /** Construct the sequence. */
  public A231317() {
    super(1, new ColorOrbitNeighborArray(3, Directions.BOTH_DIAGONALS, true, 0), 1, n -> new int[] {n + 1, 2});
  }
}
