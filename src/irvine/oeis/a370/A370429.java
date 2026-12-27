package irvine.oeis.a370;

import irvine.oeis.GreedyBitwiseSelection;

/**
 * A370429 Lexicographically earliest sequence of distinct nonnegative integers such that for any n &gt;= 0, n OR a(n) is a binary palindrome (where OR denotes the bitwise OR operator).
 * @author Gregory Morse
 */
public class A370429 extends GreedyBitwiseSelection {

  /** Construct the sequence. */
  public A370429() {
    super(0, 0, -1, Rule.INDEX_OR_PALINDROME);
  }
}
