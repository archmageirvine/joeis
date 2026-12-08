package irvine.oeis.a320;

import irvine.math.padic.PAdicSeries;
import irvine.oeis.LambdaSequence;

/**
 * A320814 Approximation of the 2-adic integer exp(4) up to 2^n.
 * @author Gregory Morse
 */
public class A320814 extends LambdaSequence {

  /** Construct the sequence. */
  public A320814() {
    super(0, PAdicSeries.exp(2, 4).approximants(0));
  }
}
