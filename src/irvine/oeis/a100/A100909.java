package irvine.oeis.a100;

import irvine.oeis.LambdaSequence;
import irvine.oeis.base.DigitEdits;

/**
 * A100909 Concatenate number of occurrences in n of each decimal digit from 0 to 9 and drop leading zeros.
 * @author Gregory Morse
 */
public class A100909 extends LambdaSequence {

  /** Construct the sequence. */
  public A100909() {
    super(0, n -> DigitEdits.digitTally(n, false));
  }
}
