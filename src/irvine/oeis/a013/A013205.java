package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013205 Expansion of e.g.f. log(sech(x) + arctan(x)).
 * @author Sean A. Irvine
 */
public class A013205 extends EgfSequence {

  /** Construct the sequence. */
  public A013205() {
    super(0, "log((sech(x)+atan(x)))");
  }
}
