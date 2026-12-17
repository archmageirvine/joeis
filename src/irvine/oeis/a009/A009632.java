package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009632 Expansion of sinh(x)/cosh(log(1+x)).
 * @author Sean A. Irvine
 */
public class A009632 extends EgfSequence {

  /** Construct the sequence. */
  public A009632() {
    super(0, "sinh(x)/cosh(log(1+x))");
  }
}
