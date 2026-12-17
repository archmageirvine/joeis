package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009389 Expansion of log(1+tanh(x))*cosh(x).
 * @author Sean A. Irvine
 */
public class A009389 extends EgfSequence {

  /** Construct the sequence. */
  public A009389() {
    super(0, "log(1+tanh(x))*cosh(x)");
  }
}
