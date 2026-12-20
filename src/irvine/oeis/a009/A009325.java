package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009325 E.g.f.: Expansion of log(1+log(1+x)^2) = 2*x^2/2!  -6*x^3/3! +10*x^4/4! -...
 * @author Sean A. Irvine
 */
public class A009325 extends EgfSequence {

  /** Construct the sequence. */
  public A009325() {
    super(0, "log(1+log(1+x)^2)");
  }
}
