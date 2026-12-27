package irvine.oeis.a338;

import irvine.oeis.GreedyBitwiseSelection;

/**
 * A338823 Lexicographically earliest sequence of positive integers such that for any distinct m and n, a(m) OR a(m+1) &lt;&gt; a(n) OR a(n+1) (where OR denotes the bitwise OR operator).
 * @author Gregory Morse
 */
public class A338823 extends GreedyBitwiseSelection {

  /** Construct the sequence. */
  public A338823() {
    super(1, 1, 1, Rule.EDGE_OR);
  }
}
