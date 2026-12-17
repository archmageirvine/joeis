package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013203 Expansion of e.g.f. log(sech(x) + arcsin(x)).
 * @author Sean A. Irvine
 */
public class A013203 extends EgfSequence {

  /** Construct the sequence. */
  public A013203() {
    super(0, "log((sech(x)+asin(x)))");
  }
}
