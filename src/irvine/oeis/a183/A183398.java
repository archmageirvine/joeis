package irvine.oeis.a183;

import irvine.oeis.ColorOrbitNeighborArray;
import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.triangle.ArraySelector;

/**
 * A183398 Half the number of n X n binary arrays with no element equal to a strict majority of its diagonal and antidiagonal neighbors.
 * @author Gregory Morse
 */
public class A183398 extends ArraySelector {

  /** Construct the sequence. */
  public A183398() {
    super(1, new ColorOrbitNeighborArray(2, Directions.BOTH_DIAGONALS, true, 0), 1, n -> new int[] {n, n});
  }
}
