package irvine.oeis.a008;

import irvine.oeis.gf.EgfSequence;

/**
 * A008775 Expansion of e.g.f. 2/(1 + cos x * cosh x) in powers of x^4.
 * @author Sean A. Irvine
 */
public class A008775 extends EgfSequence {

  /** Construct the sequence. */
  public A008775() {
    super(0, 4, "2/(1+cos(x)*cosh(x))");
  }
}
