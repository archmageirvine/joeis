package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013010 Expansion of e.g.f. log(cos(x) + arcsin(x)).
 * @author Sean A. Irvine
 */
public class A013010 extends EgfSequence {

  /** Construct the sequence. */
  public A013010() {
    super(0, "log((cos(x)+asin(x)))");
  }
}
