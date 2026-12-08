package irvine.oeis.a309;

import irvine.math.padic.PAdicSeries;
import irvine.oeis.LambdaSequence;

/**
 * A309888 Coefficients of 5-adic expansion of exp(5).
 * @author Gregory Morse
 */
public class A309888 extends LambdaSequence {

  /** Construct the sequence. */
  public A309888() {
    super(0, PAdicSeries.exp(5, 5).digits(0));
  }
}
