package irvine.oeis.a058;

import irvine.oeis.gf.GfSequence;

/**
 * A058815 Numerators in expansion of exp(exp(x)-1)/(2-x).
 * @author Sean A. Irvine
 */
public class A058815 extends GfSequence {

  /** Construct the sequence. */
  public A058815() {
    super(0, "exp(exp(x)-1)/(2-x)");
  }
}
