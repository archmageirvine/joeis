package irvine.oeis.a208;

import irvine.oeis.GridColorPartitions;
import irvine.oeis.GridColorPartitions.Board;
import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.triangle.ArraySelector;

/**
 * A208297
 * @author Gregory Morse
 */
public class A208297 extends ArraySelector {

  /** Construct the sequence. */
  public A208297() {
    super(1, new GridColorPartitions(Board.ALL, Directions.HORIZONTAL_ANTIDIAGONAL), 1, n -> new int[] {n, 3});
  }
}
