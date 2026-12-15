package irvine.oeis.a208;

import irvine.oeis.GridColorPartitions;
import irvine.oeis.GridColorPartitions.Board;
import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.triangle.ArraySelector;

/**
 * A208095
 * @author Gregory Morse
 */
public class A208095 extends ArraySelector {

  /** Construct the sequence. */
  public A208095() {
    super(0, new GridColorPartitions(Board.ALL, Directions.DIAGONAL_ANTIDIAGONAL), 0, n -> new int[] {n, 5});
  }
}
