package irvine.oeis.a215;

import irvine.oeis.GridColorPartitions;
import irvine.oeis.GridColorPartitions.Board;
import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.triangle.ArraySelector;

/**
 * A215844
 * @author Gregory Morse
 */
public class A215844 extends ArraySelector {

  /** Construct the sequence. */
  public A215844() {
    super(1, new GridColorPartitions(Board.EVEN, Directions.KING), 1, n -> new int[] {n, 3});
  }
}
