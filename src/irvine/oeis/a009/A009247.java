package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009247 Expansion of exp(tan(x)*cosh(x)).
 * @author Sean A. Irvine
 */
public class A009247 extends EgfSequence {

  /** Construct the sequence. */
  public A009247() {
    super(0, "exp((tan(x)*cosh(x)))");
  }
}
