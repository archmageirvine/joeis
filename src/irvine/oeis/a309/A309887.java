package irvine.oeis.a309;

import irvine.math.padic.PAdicSeries;
import irvine.oeis.LambdaSequence;

/**
 * A309887 Coefficients of 4-adic expansion of exp(4).
 * @author Gregory Morse
 */
public class A309887 extends LambdaSequence {

  /** Construct the sequence. */
  public A309887() {
    super(0, PAdicSeries.exp(4, 4).digits(0));
  }
}
