package irvine.oeis.a079;

import irvine.oeis.games.CubeCornerDistances;

/**
 * A079761 Number of positions that are exactly n moves from the starting position in the 2 X 2 X 2 Rubik cube puzzle counting a half-turn as a single move.
 * @author Georg Fischer
 */
public class A079761 extends CubeCornerDistances {

  /** Construct the sequence. */
  public A079761() {
    super(3, 3);
  }
}
