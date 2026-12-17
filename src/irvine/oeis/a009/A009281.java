package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009281 Expansion of e.g.f. exp(x)*cosh(log(1+x)).
 * @author Sean A. Irvine
 */
public class A009281 extends EgfSequence {

  /** Construct the sequence. */
  public A009281() {
    super(0, "exp(x)*cosh(log(1+x))");
  }
}
