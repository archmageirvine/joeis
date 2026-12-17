package irvine.oeis.a307;

import irvine.oeis.gf.EgfSequence;

/**
 * A307978 Expansion of e.g.f. exp((sinh(x) - sin(x))/2).
 * @author Sean A. Irvine
 */
public class A307978 extends EgfSequence {

  /** Construct the sequence. */
  public A307978() {
    super(0, "exp(((sinh(x)-sin(x))/2))");
  }
}
