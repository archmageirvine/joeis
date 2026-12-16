package irvine.oeis.a208;

import irvine.oeis.GridColorPartitions;
import irvine.oeis.GridColorPartitions.Board;
import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.triangle.ArraySelector;

/**
 * A208307 Number of 7 X n nonnegative integer arrays with new values 0 upwards introduced in row major order and no element equal to any horizontal or antidiagonal neighbor (colorings ignoring permutations of colors).
 * @author Gregory Morse
 */
public class A208307 extends ArraySelector {

  /** Construct the sequence. */
  public A208307() {
    super(0, new GridColorPartitions(Board.ALL, Directions.HORIZONTAL_ANTIDIAGONAL), 0, n -> new int[] {7, n});
  }
}
