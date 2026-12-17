package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009211 Expansion of exp(sin(x)*cosh(x)).
 * @author Sean A. Irvine
 */
public class A009211 extends EgfSequence {

  /** Construct the sequence. */
  public A009211() {
    super(0, "exp((sin(x)*cosh(x)))");
  }
}
