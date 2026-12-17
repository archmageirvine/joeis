package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009413 Expansion of log(1+x)*cosh(sinh(x)).
 * @author Sean A. Irvine
 */
public class A009413 extends EgfSequence {

  /** Construct the sequence. */
  public A009413() {
    super(0, "log(1+x)*cosh(sinh(x))");
  }
}
