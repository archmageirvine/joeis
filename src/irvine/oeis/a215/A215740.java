package irvine.oeis.a215;

import irvine.oeis.GridColorPartitions;
import irvine.oeis.GridColorPartitions.Board;
import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.triangle.ArraySelector;

/**
 * A215740
 * @author Gregory Morse
 */
public class A215740 extends ArraySelector {

  /** Construct the sequence. */
  public A215740() {
    super(1, new GridColorPartitions(Board.ODD, Directions.KING), 1, n -> new int[] {n, 3});
  }
}
