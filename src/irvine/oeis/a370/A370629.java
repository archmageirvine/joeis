package irvine.oeis.a370;

import irvine.oeis.a332.A332022;

/**
 * A370629 Lexicographically earliest sequence of distinct positive integers such that for any n &gt; 0, the Zeckendorf expansions of n and a(n) have exactly one common term.
 * @author Gregory Morse
 */
public class A370629 extends A332022 {

  /** Construct the sequence. */
  public A370629() {
    super(1);
  }

  @Override
  protected boolean accept(final int n, final int k) {
    return bits(n).and(bits(k)).bitCount() == 1;
  }
}
