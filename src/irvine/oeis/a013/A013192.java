package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013192 Expansion of e.g.f. log(cosh(x) + arctanh(x)).
 * @author Sean A. Irvine
 */
public class A013192 extends EgfSequence {

  /** Construct the sequence. */
  public A013192() {
    super(0, "log((cosh(x)+atanh(x)))");
  }
}
