package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009243 Expansion of exp(tan(x))*x.
 * @author Sean A. Irvine
 */
public class A009243 extends EgfSequence {

  /** Construct the sequence. */
  public A009243() {
    super(0, "x*exp(tan(x))");
  }
}
