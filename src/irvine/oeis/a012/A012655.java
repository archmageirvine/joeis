package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012655 Expansion of e.g.f. arcsinh(tanh(x) * log(x+1)).
 * @author Sean A. Irvine
 */
public class A012655 extends EgfSequence {

  /** Construct the sequence. */
  public A012655() {
    super(0, "asinh((tanh(x)*log(1+x)))");
  }
}
