package irvine.oeis.a208;

import irvine.oeis.GridColorPartitions;
import irvine.oeis.GridColorPartitions.Board;
import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.triangle.ArraySelector;

/**
 * A208093
 * @author Gregory Morse
 */
public class A208093 extends ArraySelector {

  /** Construct the sequence. */
  public A208093() {
    super(1, new GridColorPartitions(Board.ALL, Directions.DIAGONAL_ANTIDIAGONAL), 1, n -> new int[] {n, 3});
  }
}
