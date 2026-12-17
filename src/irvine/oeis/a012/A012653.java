package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012653 Expansion of e.g.f. arctan(tanh(x) * log(x+1)).
 * @author Sean A. Irvine
 */
public class A012653 extends EgfSequence {

  /** Construct the sequence. */
  public A012653() {
    super(0, "atan((tanh(x)*log(1+x)))");
  }
}
