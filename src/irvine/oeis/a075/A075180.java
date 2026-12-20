package irvine.oeis.a075;

import irvine.math.function.Functions;
import irvine.oeis.LambdaSequence;

/**
 * A075180 Denominators from e.g.f. 1/(1-exp(-x)) - 1/x.
 * @author Sean A. Irvine
 */
public class A075180 extends LambdaSequence {

  /** Construct the sequence. */
  public A075180() {
    super(0, n -> Functions.BERNOULLI.q(n + 1).divide(n + 1).den());
  }
}
