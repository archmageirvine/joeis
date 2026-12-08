package irvine.oeis.a274;

import irvine.oeis.GreedySquareSpiral;

/**
 * A274640 Counterclockwise square spiral constructed by greedy algorithm, so that each row, column, and diagonal contains distinct numbers.
 * contains distinct numbers.
 * @author Gregory Morse
 */
public class A274640 extends GreedySquareSpiral {

  /** Construct the sequence. */
  public A274640() {
    super(0, 1, Rule.QUEEN);
  }
}
