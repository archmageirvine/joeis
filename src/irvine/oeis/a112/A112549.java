package irvine.oeis.a112;

import irvine.oeis.LambdaSequence;
import irvine.oeis.RollingDigitSumSequence;

/**
 * A112549
 * @author Gregory Morse
 */
public class A112549 extends LambdaSequence {

  /** Construct the sequence. */
  public A112549() {
    super(1, n -> RollingDigitSumSequence.period(Math.toIntExact(n), 3));
  }
}
