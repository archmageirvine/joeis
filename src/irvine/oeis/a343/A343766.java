package irvine.oeis.a343;

import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.TernaryWord;

/**
 * A343766 Lexicographically earliest sequence of distinct integers such that a(0) = 0 and the balanced ternary expansions of two consecutive terms differ by a single digit, as far to the right as possible.
 * @author Gregory Morse
 */
public class A343766 extends LambdaSequence {

  /** Construct the sequence. */
  public A343766() {
    super(0, n -> TernaryWord.gray(n, true));
  }
}
