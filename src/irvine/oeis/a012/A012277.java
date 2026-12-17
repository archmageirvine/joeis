package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012277 Expansion of e.g.f. arcsinh(exp(x)*log(x+1)).
 * @author Sean A. Irvine
 */
public class A012277 extends EgfSequence {

  /** Construct the sequence. */
  public A012277() {
    super(0, "asinh((exp(x)*log(1+x)))");
  }
}
