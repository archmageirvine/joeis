package irvine.oeis.a003;

import irvine.oeis.gf.EgfSequence;

/**
 * A003727 Expansion of e.g.f. exp(x * cosh(x)).
 * @author Sean A. Irvine
 */
public class A003727 extends EgfSequence {

  /** Construct the sequence. */
  public A003727() {
    super(0, "exp(x*cosh(x))");
  }
}
