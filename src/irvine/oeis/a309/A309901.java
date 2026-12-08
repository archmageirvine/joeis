package irvine.oeis.a309;

import irvine.math.padic.PAdicSeries;
import irvine.oeis.LambdaSequence;

/**
 * A309901 Approximation of the 3-adic integer exp(-3) up to 3^n.
 * @author Gregory Morse
 */
public class A309901 extends LambdaSequence {

  /** Construct the sequence. */
  public A309901() {
    super(0, PAdicSeries.exp(3, -3).approximants(0));
  }
}
