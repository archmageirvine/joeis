package irvine.oeis.a367;

import irvine.oeis.GreedyBitwiseSelection;

/**
 * A367262 Lexicographically earliest sequence of distinct nonnegative integers such that the values a(0) XOR ... XOR a(k) (for some k &gt;= 0) are all distinct (where XOR denotes the bitwise XOR operator).
 * @author Gregory Morse
 */
public class A367262 extends GreedyBitwiseSelection {

  /** Construct the sequence. */
  public A367262() {
    super(0, 0, -1, Rule.PREFIX_UNIQUE);
  }
}
