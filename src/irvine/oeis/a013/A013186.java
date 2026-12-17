package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013186 Expansion of e.g.f. log(cosh(x) + arcsin(x)).
 * @author Sean A. Irvine
 */
public class A013186 extends EgfSequence {

  /** Construct the sequence. */
  public A013186() {
    super(0, "log((cosh(x)+asin(x)))");
  }
}
