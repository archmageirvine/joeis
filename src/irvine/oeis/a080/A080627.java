package irvine.oeis.a080;

import irvine.games.RubikCube.RubikMove;
import irvine.oeis.games.RubikDistances;

/**
 * A080627 Consider 3 X 3 X 3 Rubik cube, but only allow the squares group to act; sequence gives number of positions that are exactly n moves from the start.
 * @author Georg Fischer
 */
public class A080627 extends RubikDistances {

  /** Construct the sequence. */
  public A080627() {
    super(RubikMove.U, RubikMove.D, RubikMove.F, RubikMove.B, RubikMove.L, RubikMove.R);
  }
}
