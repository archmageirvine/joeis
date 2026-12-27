package irvine.oeis.a227;

import irvine.math.function.Functions;
import irvine.oeis.LambdaSequence;

/**
 * A227571 Denominators of rationals with e.g.f. D(3,x), a Debye function.
 * @author Gregory Morse
 */
public class A227571 extends LambdaSequence {

  /** Construct the sequence. */
  public A227571() {
    super(0, n -> Functions.BERNOULLI.q(n).multiply(3).divide(n + 3).den());
  }
}
