package irvine.oeis.a317;

import irvine.oeis.games.TicTacToe;

/**
 * A317401 Number of distinct (up to rotation and reflection) tic-tac-toe positions with n tokens which allow a winning strategy for X.
 * @author Georg Fischer
 */
public class A317401 extends TicTacToe {

  /** Construct the sequence. */
  public A317401() {
    super(Count.X_WINS);
  }
}
