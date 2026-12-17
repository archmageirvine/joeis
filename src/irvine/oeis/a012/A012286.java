package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012286 Expansion of e.g.f.: tanh(sin(x)*log(x+1)).
 * @author Sean A. Irvine
 */
public class A012286 extends EgfSequence {

  /** Construct the sequence. */
  public A012286() {
    super(0, "tanh((sin(x)*log(1+x)))");
  }
}
