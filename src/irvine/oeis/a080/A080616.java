package irvine.oeis.a080;

import irvine.games.RubikCube.RubikMove;
import irvine.oeis.games.RubikDistances;

/**
 * A080616 Consider 3 X 3 X 3 Rubik cube, but only allow the moves T2, F2, R2; sequence gives number of positions that are exactly n moves from the start.
 * @author Georg Fischer
 */
public class A080616 extends RubikDistances {

  /** Construct the sequence. */
  public A080616() {
    super(RubikMove.U, RubikMove.F, RubikMove.R);
  }
}
