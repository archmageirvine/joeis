package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009385 E.g.f. log(1 + tanh(sinh(x))).
 * @author Sean A. Irvine
 */
public class A009385 extends EgfSequence {

  /** Construct the sequence. */
  public A009385() {
    super(0, "log(1+tanh(sinh(x)))");
  }
}
