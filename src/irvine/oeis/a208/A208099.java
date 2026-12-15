package irvine.oeis.a208;

import irvine.oeis.GridColorPartitions;
import irvine.oeis.GridColorPartitions.Board;
import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.triangle.ArraySelector;

/**
 * A208099
 * @author Gregory Morse
 */
public class A208099 extends ArraySelector {

  /** Construct the sequence. */
  public A208099() {
    super(0, new GridColorPartitions(Board.ALL, Directions.DIAGONAL_ANTIDIAGONAL), 0, n -> new int[] {4, n});
  }
}
