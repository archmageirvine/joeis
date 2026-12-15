package irvine.oeis.a112;

import irvine.oeis.LambdaSequence;
import irvine.oeis.RollingDigitSumSequence;

/**
 * A112586
 * @author Gregory Morse
 */
public class A112586 extends LambdaSequence {

  /** Construct the sequence. */
  public A112586() {
    super(1, n -> RollingDigitSumSequence.period(Math.toIntExact(n), 7));
  }
}
