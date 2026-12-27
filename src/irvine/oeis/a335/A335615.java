package irvine.oeis.a335;

import irvine.oeis.GreedyBitwiseSelection;

/**
 * A335615 Lexicographically earliest sequence of distinct nonnegative integers such that for any n &gt;= 0, n AND a(n) is a square (where AND denotes the bitwise AND operator).
 * @author Gregory Morse
 */
public class A335615 extends GreedyBitwiseSelection {

  /** Construct the sequence. */
  public A335615() {
    super(0, 0, -1, Rule.INDEX_AND_SQUARE);
  }
}
