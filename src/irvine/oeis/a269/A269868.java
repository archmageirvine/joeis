package irvine.oeis.a269;

import irvine.oeis.GreedyBitwiseSelection;

/**
 * A269868 Lexicographically earliest sequence of distinct positive integers such that all values of (a(n) XOR n) are distinct.
 * @author Gregory Morse
 */
public class A269868 extends GreedyBitwiseSelection {

  /** Construct the sequence. */
  public A269868() {
    super(1, 1, -1, Rule.INDEX_XOR);
  }
}
