package irvine.oeis.a309;

import irvine.math.padic.PAdicSeries;
import irvine.oeis.LambdaSequence;

/**
 * A309902 Approximation of the 5-adic integer exp(5) up to 5^n.
 * @author Gregory Morse
 */
public class A309902 extends LambdaSequence {

  /** Construct the sequence. */
  public A309902() {
    super(0, PAdicSeries.exp(5, 5).approximants(0));
  }
}
