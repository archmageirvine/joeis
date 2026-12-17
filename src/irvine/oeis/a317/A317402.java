package irvine.oeis.a317;

import irvine.oeis.games.TicTacToe;

/**
 * A317402 Number of distinct (up to rotation and reflection) tic-tac-toe positions with n tokens which allow a winning strategy for O.
 * @author Georg Fischer
 */
public class A317402 extends TicTacToe {

  /** Construct the sequence. */
  public A317402() {
    super(Count.O_WINS);
  }
}
