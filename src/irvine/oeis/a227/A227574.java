package irvine.oeis.a227;

import irvine.math.function.Functions;
import irvine.oeis.LambdaSequence;

/**
 * A227574 Denominators of rationals with e.g.f. D(4,x), a Debye function.
 * @author Gregory Morse
 */
public class A227574 extends LambdaSequence {

  /** Construct the sequence. */
  public A227574() {
    super(0, n -> Functions.BERNOULLI.q(n).multiply(4).divide(n + 4).den());
  }
}
