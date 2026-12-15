package irvine.oeis.a208;

import irvine.oeis.GridColorPartitions;
import irvine.oeis.GridColorPartitions.Board;
import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.triangle.ArraySelector;

/**
 * A208298
 * @author Gregory Morse
 */
public class A208298 extends ArraySelector {

  /** Construct the sequence. */
  public A208298() {
    super(1, new GridColorPartitions(Board.ALL, Directions.HORIZONTAL_ANTIDIAGONAL), 1, n -> new int[] {n, 4});
  }
}
