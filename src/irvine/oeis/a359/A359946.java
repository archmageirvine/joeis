package irvine.oeis.a359;

import irvine.oeis.GreedyBitwiseSelection;

/**
 * A359946 Lexicographically earliest sequence of distinct positive integers such that for any n &gt; 0, n XOR a(n) is a prime number (where XOR denotes the bitwise XOR operator).
 * @author Gregory Morse
 */
public class A359946 extends GreedyBitwiseSelection {

  /** Construct the sequence. */
  public A359946() {
    super(1, 1, -1, Rule.INDEX_PRIME_XOR);
  }
}
