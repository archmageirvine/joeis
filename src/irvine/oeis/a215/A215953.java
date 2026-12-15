package irvine.oeis.a215;

import irvine.oeis.GridColorPartitions;
import irvine.oeis.GridColorPartitions.Board;
import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.triangle.ArraySelector;

/**
 * A215953
 * @author Gregory Morse
 */
public class A215953 extends ArraySelector {

  /** Construct the sequence. */
  public A215953() {
    super(1, new GridColorPartitions(Board.EVEN, Directions.VERTICAL_DIAGONAL), 1, n -> new int[] {n, 2});
  }
}
