package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013474 Expansion of cos(cos(x)-cosh(x)).
 * @author Sean A. Irvine
 */
public class A013474 extends EgfSequence {

  /** Construct the sequence. */
  public A013474() {
    super(0, 4, "cos((cos(x)-cosh(x)))");
  }
}
