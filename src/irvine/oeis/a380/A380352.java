package irvine.oeis.a380;

import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.TernaryDigitTransform;

/**
 * A380352 In the ternary expansion of n, from right to left: replace the second, fourth, sixth, etc. nonzero digit, says d, by 3-d.
 * @author Gregory Morse
 */
public class A380352 extends LambdaSequence {

  /** Construct the sequence. */
  public A380352() {
    super(0, n -> TernaryDigitTransform.alternate(n, true, 1));
  }
}
