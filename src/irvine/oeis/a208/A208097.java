package irvine.oeis.a208;

import irvine.oeis.GridColorPartitions;
import irvine.oeis.GridColorPartitions.Board;
import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.triangle.ArraySelector;

/**
 * A208097 Number of 2 X n nonnegative integer arrays with new values 0 upwards introduced in row major order and no element equal to any horizontal, diagonal or antidiagonal neighbor (colorings ignoring permutations of colors).
 * @author Gregory Morse
 */
public class A208097 extends ArraySelector {

  /** Construct the sequence. */
  public A208097() {
    super(1, new GridColorPartitions(Board.ALL, Directions.DIAGONAL_ANTIDIAGONAL), 1, n -> new int[] {2, n});
  }
}
