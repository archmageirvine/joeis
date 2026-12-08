package irvine.oeis.a309;

import irvine.math.padic.PAdicSeries;
import irvine.oeis.LambdaSequence;

/**
 * A309866 Coefficients of 3-adic expansion of exp(-3).
 * @author Gregory Morse
 */
public class A309866 extends LambdaSequence {

  /** Construct the sequence. */
  public A309866() {
    super(0, PAdicSeries.exp(3, -3).digits(0));
  }
}
