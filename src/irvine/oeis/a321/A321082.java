package irvine.oeis.a321;

import irvine.math.padic.PAdicSeries;
import irvine.oeis.LambdaSequence;

/**
 * A321082 Approximations up to 2^n for 2-adic integer log_(-3)(5).
 * @author Gregory Morse
 */
public class A321082 extends LambdaSequence {

  /** Construct the sequence. */
  public A321082() {
    super(2, PAdicSeries.log(2, 5, -3).approximants(-2));
  }
}
