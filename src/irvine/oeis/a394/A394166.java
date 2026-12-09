package irvine.oeis.a394;

import irvine.oeis.GreedyBitConflictSequence;

/**
 * A394166 Lexicographically earliest sequence of distinct nonnegative integers whose binary plot has no two pixels at a knights' move's distance.
 * at a knights' move's distance.
 * @author Gregory Morse
 */
public class A394166 extends GreedyBitConflictSequence {

  /** Construct the sequence. */
  public A394166() {
    super(Rule.KNIGHT);
  }
}
