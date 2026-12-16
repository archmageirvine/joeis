package irvine.oeis.a208;

import irvine.oeis.GridColorPartitions;
import irvine.oeis.GridColorPartitions.Board;
import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.triangle.ArraySelector;

/**
 * A208051 Number of n X 3 nonnegative integer arrays with new values 0 upwards introduced in row major order and no element equal to any horizontal, vertical or antidiagonal neighbor (colorings ignoring permutations of colors).
 * @author Gregory Morse
 */
public class A208051 extends ArraySelector {

  /** Construct the sequence. */
  public A208051() {
    super(1, new GridColorPartitions(Board.ALL, Directions.VERTICAL_ANTIDIAGONAL), 1, n -> new int[] {n, 3});
  }
}
