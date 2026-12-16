package irvine.oeis.a207;

import irvine.oeis.GridColorPartitions;
import irvine.oeis.GridColorPartitions.Board;
import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.triangle.ArraySelector;

/**
 * A207978 Number of n X 2 nonnegative integer arrays with new values 0 upwards introduced in row major order and no element equal to any diagonal or antidiagonal neighbor (colorings ignoring permutations of colors).
 * @author Gregory Morse
 */
public class A207978 extends ArraySelector {

  /** Construct the sequence. */
  public A207978() {
    super(0, new GridColorPartitions(Board.ALL, Directions.BOTH_DIAGONALS), 0, n -> new int[] {n, 2});
  }
}
