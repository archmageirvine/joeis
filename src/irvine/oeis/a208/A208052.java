package irvine.oeis.a208;

import irvine.oeis.GridColorPartitions;
import irvine.oeis.GridColorPartitions.Board;
import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.triangle.ArraySelector;

/**
 * A208052
 * @author Gregory Morse
 */
public class A208052 extends ArraySelector {

  /** Construct the sequence. */
  public A208052() {
    super(1, new GridColorPartitions(Board.ALL, Directions.VERTICAL_ANTIDIAGONAL), 1, n -> new int[] {n, 4});
  }
}
