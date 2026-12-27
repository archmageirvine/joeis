package irvine.oeis.a336;

import irvine.oeis.GreedyBitwiseSelection;

/**
 * A336817 Lexicographically earliest sequence of distinct positive numbers such that for any n &gt; 0, a(n) XOR a(n+1) is a prime number (where XOR denotes the bitwise XOR operator).
 * @author Gregory Morse
 */
public class A336817 extends GreedyBitwiseSelection {

  /** Construct the sequence. */
  public A336817() {
    super(1, 1, 1, Rule.EDGE_PRIME_XOR);
  }
}
