package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009827 Expansion of tanh(x)*cosh(log(1+x)).
 * @author Sean A. Irvine
 */
public class A009827 extends EgfSequence {

  /** Construct the sequence. */
  public A009827() {
    super(0, "cosh(log(1+x))*tanh(x)");
  }
}
