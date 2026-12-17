package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009216 E.g.f.: exp(sin(x)/exp(x)).
 * @author Sean A. Irvine
 */
public class A009216 extends EgfSequence {

  /** Construct the sequence. */
  public A009216() {
    super(0, "exp(sin(x)/exp(x))");
  }
}
