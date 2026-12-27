package irvine.oeis.a355;

import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.DivisorDigitFunctions;

/**
 * A355143 Product of middle divisors of n, or 0 if there are no middle divisors of n.
 * @author Gregory Morse
 */
public class A355143 extends LambdaSequence {

  /** Construct the sequence. */
  public A355143() {
    super(1, n -> DivisorDigitFunctions.middleProduct(n));
  }
}
