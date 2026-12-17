package irvine.oeis.a007;

import irvine.oeis.gf.EgfSequence;

/**
 * A007120 Expansion of e.g.f. (1+x)^(1-x).
 * @author Sean A. Irvine
 */
public class A007120 extends EgfSequence {

  /** Construct the sequence. */
  public A007120() {
    super(0, "exp(((1-x)*log(1+x)))");
  }
}
