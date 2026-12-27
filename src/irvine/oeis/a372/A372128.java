package irvine.oeis.a372;

import irvine.oeis.GreedyBitwiseSelection;

/**
 * A372128 Lexicographically earliest sequence of distinct positive integers such that for any n &gt; 0, a(2*n+1) = a(2*n) OR a(n) (where OR denotes the  bitwise OR operator).
 * @author Gregory Morse
 */
public class A372128 extends GreedyBitwiseSelection {

  /** Construct the sequence. */
  public A372128() {
    super(1, 1, -1, Rule.PAIR_OR);
  }
}
