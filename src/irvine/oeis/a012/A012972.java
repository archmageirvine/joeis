package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012972 Expansion of e.g.f. log(arctan(x) + exp(x)).
 * @author Sean A. Irvine
 */
public class A012972 extends EgfSequence {

  /** Construct the sequence. */
  public A012972() {
    super(0, "log((atan(x)+exp(x)))");
  }
}
