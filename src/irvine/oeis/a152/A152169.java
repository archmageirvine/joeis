package irvine.oeis.a152;

import irvine.oeis.games.CubeCornerDistances;

/**
 * A152169 Number of positions that are exactly n moves from the starting position in the 2 X 2 X 2 Rubik cube puzzle using only one-way quarter moves.
 * @author Georg Fischer
 */
public class A152169 extends CubeCornerDistances {

  /** Construct the sequence. */
  public A152169() {
    super(3, 1);
  }
}
