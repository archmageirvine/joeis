package irvine.oeis.a321;

import irvine.math.padic.PAdicSeries;
import irvine.oeis.LambdaSequence;

/**
 * A321691 Approximations up to 2^n for the 2-adic integer log(-3).
 * @author Gregory Morse
 */
public class A321691 extends LambdaSequence {

  /** Construct the sequence. */
  public A321691() {
    super(0, PAdicSeries.log(2, -3).approximants(0));
  }
}
