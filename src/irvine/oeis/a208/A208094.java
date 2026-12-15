package irvine.oeis.a208;

import irvine.oeis.GridColorPartitions;
import irvine.oeis.GridColorPartitions.Board;
import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.triangle.ArraySelector;

/**
 * A208094
 * @author Gregory Morse
 */
public class A208094 extends ArraySelector {

  /** Construct the sequence. */
  public A208094() {
    super(0, new GridColorPartitions(Board.ALL, Directions.DIAGONAL_ANTIDIAGONAL), 0, n -> new int[] {n, 4});
  }
}
