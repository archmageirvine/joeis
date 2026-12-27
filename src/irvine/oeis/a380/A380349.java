package irvine.oeis.a380;

import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.TernaryDigitTransform;

/**
 * A380349 In the ternary expansion of n, from left to right: replace the first, third, fifth, etc. nonzero digit, says d, by 3-d.
 * @author Gregory Morse
 */
public class A380349 extends LambdaSequence {

  /** Construct the sequence. */
  public A380349() {
    super(0, n -> TernaryDigitTransform.alternate(n, false, 0));
  }
}
