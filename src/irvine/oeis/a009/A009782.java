package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009782 E.g.f.: expansion of tanh(log(1+x))/exp(x).
 * @author Sean A. Irvine
 */
public class A009782 extends EgfSequence {

  /** Construct the sequence. */
  public A009782() {
    super(0, "tanh(log(1+x))/exp(x)");
  }
}
