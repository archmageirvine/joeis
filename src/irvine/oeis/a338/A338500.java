package irvine.oeis.a338;

import irvine.oeis.GreedyBitwiseSelection;

/**
 * A338500 Lexicographically earliest sequence of distinct nonnegative terms such that for any n &gt;= 0, a(n) AND a(n+1) is a square (where AND denotes the bitwise AND operator).
 * @author Gregory Morse
 */
public class A338500 extends GreedyBitwiseSelection {

  /** Construct the sequence. */
  public A338500() {
    super(0, 0, 0, Rule.EDGE_AND_SQUARE);
  }
}
