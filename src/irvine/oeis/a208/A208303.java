package irvine.oeis.a208;

import irvine.oeis.GridColorPartitions;
import irvine.oeis.GridColorPartitions.Board;
import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.triangle.ArraySelector;

/**
 * A208303 Number of 3 X n nonnegative integer arrays with new values 0 upwards introduced in row major order and no element equal to any horizontal or antidiagonal neighbor (colorings ignoring permutations of colors).
 * @author Gregory Morse
 */
public class A208303 extends ArraySelector {

  /** Construct the sequence. */
  public A208303() {
    super(0, new GridColorPartitions(Board.ALL, Directions.HORIZONTAL_ANTIDIAGONAL), 0, n -> new int[] {3, n});
  }
}
