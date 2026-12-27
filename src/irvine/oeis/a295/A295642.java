package irvine.oeis.a295;

import irvine.oeis.GreedyBitwiseSelection;

/**
 * A295642 Lexicographically earliest sequence of distinct prime numbers such that, for any n &gt; 0, a(n) AND n = n (where AND denotes the binary AND operator).
 * @author Gregory Morse
 */
public class A295642 extends GreedyBitwiseSelection {

  /** Construct the sequence. */
  public A295642() {
    super(1, 1, -1, Rule.PRIME_SUPERMASK);
  }
}
