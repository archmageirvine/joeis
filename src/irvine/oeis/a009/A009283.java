package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009283 E.g.f.: exp(x + sinh(x)).
 * @author Sean A. Irvine
 */
public class A009283 extends EgfSequence {

  /** Construct the sequence. */
  public A009283() {
    super(0, "exp((x+sinh(x)))");
  }
}
