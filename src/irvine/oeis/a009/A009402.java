package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009402 Expansion of log(1+tanh(x)/exp(x)).
 * @author Sean A. Irvine
 */
public class A009402 extends EgfSequence {

  /** Construct the sequence. */
  public A009402() {
    super(0, "log(1+(tanh(x)/exp(x)))");
  }
}
