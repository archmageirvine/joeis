package irvine.oeis.a308;

import irvine.oeis.GreedySquareSpiral;

/**
 * A308890 Follow along the squares in the square spiral (as in A274640); in each square write the smallest positive number that a knight placed at that square cannot see.
 * number that a knight placed at that square cannot see.
 * @author Gregory Morse
 */
public class A308890 extends GreedySquareSpiral {

  /** Construct the sequence. */
  public A308890() {
    super(1, 1, Rule.KNIGHT);
  }
}
