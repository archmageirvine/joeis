package irvine.oeis.a048;

import irvine.oeis.games.TicTacToe;

/**
 * A048245 Number of distinct terminal tic-tac-toe positions after n plays, up to rotation and reflection.
 * @author Georg Fischer
 */
public class A048245 extends TicTacToe {

  /** Construct the sequence. */
  public A048245() {
    super(Count.TERMINAL);
  }
}
