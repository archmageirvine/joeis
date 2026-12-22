package irvine.oeis.a383;

import irvine.oeis.base.DigitPairWalk;

/**
 * A383059 Lexicographically earliest sequence of distinct nonnegative integers such that if a digit d in the digit stream (ignoring commas) is odd, the previous digit is &lt; d.
 * @author Gregory Morse
 */
public class A383059 extends DigitPairWalk {

  /** Construct the sequence. */
  public A383059() {
    super(1, 0, (a, b) -> (b & 1) == 0 || a < b, d -> true);
  }
}
