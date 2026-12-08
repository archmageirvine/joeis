package irvine.oeis.a321;

import irvine.math.padic.PAdicSeries;
import irvine.oeis.LambdaSequence;

/**
 * A321689 Approximation of the 2-adic integer exp(-4) up to 2^n.
 * @author Gregory Morse
 */
public class A321689 extends LambdaSequence {

  /** Construct the sequence. */
  public A321689() {
    super(0, PAdicSeries.exp(2, -4).approximants(0));
  }
}
