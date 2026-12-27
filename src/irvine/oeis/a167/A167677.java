package irvine.oeis.a167;

import irvine.oeis.LambdaSequence;
import irvine.oeis.base.DigitEdits;

/**
 * A167677 Replace prime digits with 1 and nonprime digits with 2.
 * @author Gregory Morse
 */
public class A167677 extends LambdaSequence {

  /** Construct the sequence. */
  public A167677() {
    super(0, n -> DigitEdits.edit(n, c -> DigitEdits.isPrimeDigit(c) ? '1' : '2'));
  }
}
