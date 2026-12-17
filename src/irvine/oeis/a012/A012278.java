package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012278 Expansion of e.g.f. arctanh(exp(x)*log(x+1)).
 * @author Sean A. Irvine
 */
public class A012278 extends EgfSequence {

  /** Construct the sequence. */
  public A012278() {
    super(0, "atanh((exp(x)*log(1+x)))");
  }
}
