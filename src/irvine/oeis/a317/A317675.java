package irvine.oeis.a317;

import irvine.math.padic.PAdicSeries;
import irvine.oeis.LambdaSequence;

/**
 * A317675 Coefficients of 3-adic expansion of exp(3).
 * @author Gregory Morse
 */
public class A317675 extends LambdaSequence {

  /** Construct the sequence. */
  public A317675() {
    super(0, PAdicSeries.exp(3, 3).digits(0));
  }
}
