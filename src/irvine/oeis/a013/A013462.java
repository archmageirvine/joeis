package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013462 Expansion of e.g.f. exp(arctan(x)-arctanh(x)).
 * @author Sean A. Irvine
 */
public class A013462 extends EgfSequence {

  /** Construct the sequence. */
  public A013462() {
    super(0, "exp((atan(x)-atanh(x)))");
  }
}
