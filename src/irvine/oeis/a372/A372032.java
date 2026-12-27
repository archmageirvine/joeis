package irvine.oeis.a372;

import irvine.oeis.GreedyBitwiseSelection;

/**
 * A372032 Lexicographically earliest sequence of distinct positive integers such that for any n &gt; 0, a(2*n+1) = a(2*n) XOR a(n) (where XOR denotes the bitwise XOR operator).
 * @author Gregory Morse
 */
public class A372032 extends GreedyBitwiseSelection {

  /** Construct the sequence. */
  public A372032() {
    super(1, 1, -1, Rule.PAIR_XOR);
  }
}
