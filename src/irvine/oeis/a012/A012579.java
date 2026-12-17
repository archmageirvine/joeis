package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012579 Expansion of e.g.f. tanh(arcsinh(x) * log(x+1)).
 * @author Sean A. Irvine
 */
public class A012579 extends EgfSequence {

  /** Construct the sequence. */
  public A012579() {
    super(0, "tanh((asinh(x)*log(1+x)))");
  }
}
