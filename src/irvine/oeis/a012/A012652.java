package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012652 Expansion of e.g.f.: tan(tanh(x) * log(x+1)).
 * @author Sean A. Irvine
 */
public class A012652 extends EgfSequence {

  /** Construct the sequence. */
  public A012652() {
    super(0, "tan((tanh(x)*log(1+x)))");
  }
}
