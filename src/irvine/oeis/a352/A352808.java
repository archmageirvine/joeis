package irvine.oeis.a352;

import irvine.oeis.GreedyBitwiseSelection;

/**
 * A352808 Lexicographically earliest sequence of distinct nonnegative integers such that for any n &gt;= 0, a(n) AND a(floor(n/2)) = 0 (where AND denotes the bitwise AND operator).
 * @author Gregory Morse
 */
public class A352808 extends GreedyBitwiseSelection {

  /** Construct the sequence. */
  public A352808() {
    super(0, 0, 0, Rule.DISJOINT_PARENT);
  }
}
