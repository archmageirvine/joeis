package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013573 Expansion of e.g.f. exp(arctanh(x)/exp(x)).
 * @author Sean A. Irvine
 */
public class A013573 extends EgfSequence {

  /** Construct the sequence. */
  public A013573() {
    super(0, "exp((atanh(x)/exp(x)))");
  }
}
