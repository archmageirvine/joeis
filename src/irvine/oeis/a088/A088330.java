package irvine.oeis.a088;

import irvine.oeis.LambdaSequence;
import irvine.oeis.base.DigitEdits;

/**
 * A088330 Sum of the remainders when n is divided by nonzero numbers obtained by deleting one digit. The sum ranges over all the digits.
 * @author Gregory Morse
 */
public class A088330 extends LambdaSequence {

  /** Construct the sequence. */
  public A088330() {
    super(10, n -> DigitEdits.deletionSum(n, 1));
  }
}
