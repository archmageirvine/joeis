package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012650 Expansion of e.g.f. sin(tanh(x) * log(x+1)).
 * @author Sean A. Irvine
 */
public class A012650 extends EgfSequence {

  /** Construct the sequence. */
  public A012650() {
    super(0, "sin((tanh(x)*log(1+x)))");
  }
}
