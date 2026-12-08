package irvine.oeis.a321;

import irvine.math.padic.PAdicSeries;
import irvine.oeis.LambdaSequence;

/**
 * A321694 Digits of the 2-adic integer log(-3).
 * @author Gregory Morse
 */
public class A321694 extends LambdaSequence {

  /** Construct the sequence. */
  public A321694() {
    super(0, PAdicSeries.log(2, -3).digits(0));
  }
}
