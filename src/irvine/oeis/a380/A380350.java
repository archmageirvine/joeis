package irvine.oeis.a380;

import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.TernaryDigitTransform;

/**
 * A380350 In the ternary expansion of n, from left to right: replace the second, fourth, sixth, etc. nonzero digit, says d, by 3-d.
 * @author Gregory Morse
 */
public class A380350 extends LambdaSequence {

  /** Construct the sequence. */
  public A380350() {
    super(0, n -> TernaryDigitTransform.alternate(n, false, 1));
  }
}
