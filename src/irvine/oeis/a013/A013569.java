package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013569 Expansion of e.g.f. exp(arcsin(x)/exp(x)).
 * @author Sean A. Irvine
 */
public class A013569 extends EgfSequence {

  /** Construct the sequence. */
  public A013569() {
    super(0, "exp((asin(x)/exp(x)))");
  }
}
