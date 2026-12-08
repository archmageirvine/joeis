package irvine.oeis.a321;

import irvine.math.padic.PAdicSeries;
import irvine.oeis.LambdaSequence;

/**
 * A321080 Approximations up to 2^n for 2-adic integer log_5(-3).
 * @author Gregory Morse
 */
public class A321080 extends LambdaSequence {

  /** Construct the sequence. */
  public A321080() {
    super(2, PAdicSeries.log(2, -3, 5).approximants(-2));
  }
}
