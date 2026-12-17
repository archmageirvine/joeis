package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012159 E.g.f.: exp(tan(arcsinh(x))).
 * @author Sean A. Irvine
 */
public class A012159 extends EgfSequence {

  /** Construct the sequence. */
  public A012159() {
    super(0, "exp(tan(asinh(x)))");
  }
}
