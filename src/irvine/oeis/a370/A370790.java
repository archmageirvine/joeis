package irvine.oeis.a370;

import irvine.oeis.GreedyBitwiseSelection;

/**
 * A370790 Lexicographically earliest sequence of distinct nonnegative integers such that for any n &gt;= 0, a(n) AND a(n+1) equals 0, a(n) or a(n+1) (where AND denotes the bitwise AND operator).
 * @author Gregory Morse
 */
public class A370790 extends GreedyBitwiseSelection {

  /** Construct the sequence. */
  public A370790() {
    super(0, 0, 0, Rule.EDGE_AND_COMPARABLE);
  }
}
