package irvine.oeis.a227;

import irvine.math.function.Functions;
import irvine.oeis.LambdaSequence;

/**
 * A227540 Denominator of the rationals obtained from the e.g.f. D(1,x), a Debye function.
 * @author Gregory Morse
 */
public class A227540 extends LambdaSequence {

  /** Construct the sequence. */
  public A227540() {
    super(0, n -> Functions.BERNOULLI.q(n).multiply(1).divide(n + 1).den());
  }
}
