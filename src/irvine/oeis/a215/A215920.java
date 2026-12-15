package irvine.oeis.a215;

import irvine.oeis.GridColorPartitions;
import irvine.oeis.GridColorPartitions.Board;
import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.triangle.ArraySelector;

/**
 * A215920
 * @author Gregory Morse
 */
public class A215920 extends ArraySelector {

  /** Construct the sequence. */
  public A215920() {
    super(1, new GridColorPartitions(Board.ODD, Directions.BOTH_DIAGONALS), 1, n -> new int[] {n, n});
  }
}
