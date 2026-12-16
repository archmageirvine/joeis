package irvine.oeis.a207;

import irvine.oeis.GridColorPartitions;
import irvine.oeis.GridColorPartitions.Board;
import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.triangle.ArraySelector;

/**
 * A207866 Number of n X 4 nonnegative integer arrays with new values 0 upwards introduced in row major order and no element equal to any horizontal or vertical neighbor (colorings ignoring permutations of colors).
 * @author Gregory Morse
 */
public class A207866 extends ArraySelector {

  /** Construct the sequence. */
  public A207866() {
    super(1, new GridColorPartitions(Board.ALL, Directions.VERTICAL), 1, n -> new int[] {n, 4});
  }
}
