package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009135 Expansion of e.g.f. cosh(log(1+x)*exp(x)).
 * @author Sean A. Irvine
 */
public class A009135 extends EgfSequence {

  /** Construct the sequence. */
  public A009135() {
    super(0, "cosh(log(1+x)*exp(x))");
  }
}
