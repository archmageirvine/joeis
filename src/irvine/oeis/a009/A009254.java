package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009254 Expansion of exp(tan(x)/cosh(x)).
 * @author Sean A. Irvine
 */
public class A009254 extends EgfSequence {

  /** Construct the sequence. */
  public A009254() {
    super(0, "exp((tan(x)/cosh(x)))");
  }
}
