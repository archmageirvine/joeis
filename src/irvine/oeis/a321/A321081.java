package irvine.oeis.a321;

import irvine.math.padic.PAdicSeries;
import irvine.oeis.LambdaSequence;

/**
 * A321081 Digits of the 2-adic integer log_5(-3).
 * @author Gregory Morse
 */
public class A321081 extends LambdaSequence {

  /** Construct the sequence. */
  public A321081() {
    super(0, PAdicSeries.log(2, -3, 5).digits(0));
  }
}
