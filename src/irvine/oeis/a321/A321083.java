package irvine.oeis.a321;

import irvine.math.padic.PAdicSeries;
import irvine.oeis.LambdaSequence;

/**
 * A321083 Digits of the 2-adic integer log_(-3)(5).
 * @author Gregory Morse
 */
public class A321083 extends LambdaSequence {

  /** Construct the sequence. */
  public A321083() {
    super(0, PAdicSeries.log(2, 5, -3).digits(0));
  }
}
