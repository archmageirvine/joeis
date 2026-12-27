package irvine.oeis.a380;

import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.TernaryDigitTransform;

/**
 * A380351 In the ternary expansion of n, from right to left: replace the first, third, fifth, etc. nonzero digit, says d, by 3-d.
 * @author Gregory Morse
 */
public class A380351 extends LambdaSequence {

  /** Construct the sequence. */
  public A380351() {
    super(0, n -> TernaryDigitTransform.alternate(n, true, 0));
  }
}
