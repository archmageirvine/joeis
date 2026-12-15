package irvine.oeis.a215;

import irvine.oeis.GridColorPartitions;
import irvine.oeis.GridColorPartitions.Board;
import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.triangle.ArraySelector;

/**
 * A215903
 * @author Gregory Morse
 */
public class A215903 extends ArraySelector {

  /** Construct the sequence. */
  public A215903() {
    super(1, new GridColorPartitions(Board.EVEN, Directions.BOTH_DIAGONALS), 1, n -> new int[] {n, 7});
  }
}
