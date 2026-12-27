package irvine.oeis.a093;

import irvine.oeis.LambdaSequence;
import irvine.oeis.base.DigitEdits;

/**
 * A093882 Sum of all the numbers formed by deleting one digit from n.
 * @author Gregory Morse
 */
public class A093882 extends LambdaSequence {

  /** Construct the sequence. */
  public A093882() {
    super(0, n -> DigitEdits.deletionSum(n, 0));
  }
}
