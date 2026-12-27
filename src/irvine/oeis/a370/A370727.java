package irvine.oeis.a370;

import irvine.oeis.GreedyBitwiseSelection;

/**
 * A370727 Lexicographically earliest sequence of distinct positive integers such that for any n &gt; 0, prime(n) AND a(n) = a(n) (where prime(n) denotes the n-th prime number and AND denotes the bitwise AND operator).
 * @author Gregory Morse
 */
public class A370727 extends GreedyBitwiseSelection {

  /** Construct the sequence. */
  public A370727() {
    super(1, 1, -1, Rule.PRIME_SUBMASK);
  }
}
