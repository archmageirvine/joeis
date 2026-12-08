package irvine.oeis.a321;

import irvine.math.padic.PAdicSeries;
import irvine.oeis.LambdaSequence;

/**
 * A321690 Approximations up to 2^n for the 2-adic integer log(5).
 * @author Gregory Morse
 */
public class A321690 extends LambdaSequence {

  /** Construct the sequence. */
  public A321690() {
    super(0, PAdicSeries.log(2, 5).approximants(0));
  }
}
