package irvine.oeis.a235;

import irvine.oeis.GreedyBitwiseSelection;

/**
 * A235262 Lexicographically earliest sequence of distinct positive integers such that the derived sequence (b(n)) = (a(n) XOR a(n+1)) contains only distinct terms (XOR stands for the binary XOR operator).
 * @author Gregory Morse
 */
public class A235262 extends GreedyBitwiseSelection {

  /** Construct the sequence. */
  public A235262() {
    super(1, 1, 1, Rule.EDGE_XOR);
  }
}
