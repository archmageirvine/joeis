package irvine.oeis.a352;

import irvine.oeis.GreedyBitwiseSelection;

/**
 * A352722 Lexicographically earliest sequence of distinct positive integers such that a(1) = 2 and for any n &gt; 0, a(n) AND a(n+1) is prime (where AND denotes the bitwise AND operator).
 * @author Gregory Morse
 */
public class A352722 extends GreedyBitwiseSelection {

  /** Construct the sequence. */
  public A352722() {
    super(1, 1, 2, Rule.EDGE_AND_PRIME);
  }
}
