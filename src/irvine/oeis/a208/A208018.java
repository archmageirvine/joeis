package irvine.oeis.a208;

import irvine.oeis.GridColorPartitions;
import irvine.oeis.GridColorPartitions.Board;
import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.triangle.ArraySelector;

/**
 * A208018
 * @author Gregory Morse
 */
public class A208018 extends ArraySelector {

  /** Construct the sequence. */
  public A208018() {
    super(1, new GridColorPartitions(Board.ALL, Directions.KING), 1, n -> new int[] {n, 3});
  }
}
