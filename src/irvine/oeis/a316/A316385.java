package irvine.oeis.a316;

import irvine.oeis.GreedyBitwiseSelection;

/**
 * A316385 Lexicographically earliest sequence of distinct positive terms such that for any n &gt; 0, a(n) AND a(2*n) = a(n) (where AND denotes the binary AND operator).
 * @author Gregory Morse
 */
public class A316385 extends GreedyBitwiseSelection {

  /** Construct the sequence. */
  public A316385() {
    super(1, 1, -1, Rule.COVER_PARENT);
  }
}
