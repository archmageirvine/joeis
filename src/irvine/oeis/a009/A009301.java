package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009301 E.g.f. exp(x/cosh(x)).
 * @author Sean A. Irvine
 */
public class A009301 extends EgfSequence {

  /** Construct the sequence. */
  public A009301() {
    super(0, "exp((x/cosh(x)))");
  }
}
