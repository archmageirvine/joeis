package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012285 Expansion of e.g.f. arcsinh(sin(x)*log(x+1)).
 * @author Sean A. Irvine
 */
public class A012285 extends EgfSequence {

  /** Construct the sequence. */
  public A012285() {
    super(0, "asinh((sin(x)*log(1+x)))");
  }
}
