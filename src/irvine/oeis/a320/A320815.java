package irvine.oeis.a320;

import irvine.math.padic.PAdicSeries;
import irvine.oeis.LambdaSequence;

/**
 * A320815 Digits of the 2-adic integer exp(4).
 * @author Gregory Morse
 */
public class A320815 extends LambdaSequence {

  /** Construct the sequence. */
  public A320815() {
    super(0, PAdicSeries.exp(2, 4).digits(0));
  }
}
