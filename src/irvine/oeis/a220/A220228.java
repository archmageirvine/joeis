package irvine.oeis.a220;

import irvine.oeis.KingNeighborArray.Directions;
import irvine.oeis.NeighborImageSequence;

/**
 * A220228
 * @author Gregory Morse
 */
public class A220228 extends NeighborImageSequence {

  /** Construct the sequence. */
  public A220228() {
    super(3, 2, Directions.VERTICAL_BOTH_DIAGONALS, -1);
  }
}
