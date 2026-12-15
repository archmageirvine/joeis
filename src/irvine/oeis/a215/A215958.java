package irvine.oeis.a215;

import irvine.oeis.GridColorPartitions;
import irvine.oeis.GridColorPartitions.Board;
import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.triangle.ArraySelector;

/**
 * A215958
 * @author Gregory Morse
 */
public class A215958 extends ArraySelector {

  /** Construct the sequence. */
  public A215958() {
    super(1, new GridColorPartitions(Board.EVEN, Directions.VERTICAL_DIAGONAL), 1, n -> new int[] {n, 7});
  }
}
