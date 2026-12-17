package irvine.oeis.a006;

import irvine.oeis.gf.EgfSequence;

/**
 * A006228 Expansion of e.g.f. exp(arcsin(x)).
 * @author Sean A. Irvine
 */
public class A006228 extends EgfSequence {

  /** Construct the sequence. */
  public A006228() {
    super(0, "exp(asin(x))");
  }
}
