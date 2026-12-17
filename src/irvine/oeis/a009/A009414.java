package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009414 Expansion of log(1+x)*cosh(tan(x)).
 * @author Sean A. Irvine
 */
public class A009414 extends EgfSequence {

  /** Construct the sequence. */
  public A009414() {
    super(0, "log(1+x)*cosh(tan(x))");
  }
}
