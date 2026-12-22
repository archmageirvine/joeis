package irvine.oeis.a382;

import irvine.oeis.base.DigitPairWalk;

/**
 * A382935 Lexicographically earliest sequence of distinct nonnegative integers such that if a digit d in the digit stream (ignoring commas) is odd, the previous digit is &gt; d.
 * @author Gregory Morse
 */
public class A382935 extends DigitPairWalk {

  /** Construct the sequence. */
  public A382935() {
    super(1, 0, (a, b) -> (b & 1) == 0 || a > b, d -> true);
  }
}
