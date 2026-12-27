package irvine.oeis.a338;

import irvine.oeis.GreedyBitwiseSelection;

/**
 * A338502 Lexicographically earliest sequence of distinct nonnegative integers such that for any n &gt; 0, a(1) XOR ... XOR a(n) is a square (where XOR denotes the bitwise XOR operator).
 * @author Gregory Morse
 */
public class A338502 extends GreedyBitwiseSelection {

  /** Construct the sequence. */
  public A338502() {
    super(1, 0, -1, Rule.PREFIX_SQUARE);
  }
}
