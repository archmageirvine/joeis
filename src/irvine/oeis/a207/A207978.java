package irvine.oeis.a207;

import irvine.oeis.GridColorPartitions;
import irvine.oeis.GridColorPartitions.Board;
import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.triangle.ArraySelector;

/**
 * A207978
 * @author Gregory Morse
 */
public class A207978 extends ArraySelector {

  /** Construct the sequence. */
  public A207978() {
    super(0, new GridColorPartitions(Board.ALL, Directions.BOTH_DIAGONALS), 0, n -> new int[] {n, 2});
  }
}
