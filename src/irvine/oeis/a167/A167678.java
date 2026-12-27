package irvine.oeis.a167;

import irvine.oeis.LambdaSequence;
import irvine.oeis.base.DigitEdits;

/**
 * A167678 Replace prime digits with 2 and nonprime digits with 1.
 * @author Gregory Morse
 */
public class A167678 extends LambdaSequence {

  /** Construct the sequence. */
  public A167678() {
    super(0, n -> DigitEdits.edit(n, c -> DigitEdits.isPrimeDigit(c) ? '2' : '1'));
  }
}
