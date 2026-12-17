package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012651 Expansion of e.g.f. arcsin(tanh(x) * log(x+1)).
 * @author Sean A. Irvine
 */
public class A012651 extends EgfSequence {

  /** Construct the sequence. */
  public A012651() {
    super(0, "asin((tanh(x)*log(1+x)))");
  }
}
