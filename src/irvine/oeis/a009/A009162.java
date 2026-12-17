package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009162 Expansion of cosh(tan(x).exp(x)).
 * @author Sean A. Irvine
 */
public class A009162 extends EgfSequence {

  /** Construct the sequence. */
  public A009162() {
    super(0, "cosh(tan(x)*exp(x))");
  }
}
