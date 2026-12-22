package irvine.oeis.a382;

import irvine.oeis.base.DigitPairWalk;

/**
 * A382621 Lexicographically earliest sequence of distinct positive integers such that if a digit d in the digit stream (ignoring commas) is even, the previous digit is &gt; d.
 * @author Gregory Morse
 */
public class A382621 extends DigitPairWalk {

  /** Construct the sequence. */
  public A382621() {
    super(1, 1, (a, b) -> (b & 1) != 0 || a > b, d -> true);
  }
}
