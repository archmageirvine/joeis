package irvine.oeis.a152;

import irvine.math.padic.PAdicSeries;
import irvine.oeis.LambdaSequence;

/**
 * A152228 2-adic expansion of log(5).
 * @author Gregory Morse
 */
public class A152228 extends LambdaSequence {

  /** Construct the sequence. */
  public A152228() {
    super(0, PAdicSeries.log(2, 5).digits(0));
  }
}
