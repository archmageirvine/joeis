package irvine.oeis.a309;

import irvine.math.padic.PAdicSeries;
import irvine.oeis.LambdaSequence;

/**
 * A309905 Approximation of the 7-adic integer exp(-7) up to 7^n.
 * @author Gregory Morse
 */
public class A309905 extends LambdaSequence {

  /** Construct the sequence. */
  public A309905() {
    super(0, PAdicSeries.exp(7, -7).approximants(0));
  }
}
