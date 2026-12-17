package irvine.oeis.a061;

import irvine.oeis.games.TicTacToe;

/**
 * A061221 Number of tic-tac-toe games won after n plays.
 * @author Georg Fischer
 */
public class A061221 extends TicTacToe {

  /** Construct the sequence. */
  public A061221() {
    super(Count.WINS);
  }
}
