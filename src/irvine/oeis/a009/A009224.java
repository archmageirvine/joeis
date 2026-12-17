package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009224 Expansion of exp(sinh(x))*x.
 * @author Sean A. Irvine
 */
public class A009224 extends EgfSequence {

  /** Construct the sequence. */
  public A009224() {
    super(0, "x*exp(sinh(x))");
  }
}
