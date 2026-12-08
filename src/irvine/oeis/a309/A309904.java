package irvine.oeis.a309;

import irvine.math.padic.PAdicSeries;
import irvine.oeis.LambdaSequence;

/**
 * A309904 Approximation of the 7-adic integer exp(7) up to 7^n.
 * @author Gregory Morse
 */
public class A309904 extends LambdaSequence {

  /** Construct the sequence. */
  public A309904() {
    super(0, PAdicSeries.exp(7, 7).approximants(0));
  }
}
