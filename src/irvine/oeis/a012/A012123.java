package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012123 Expansion of e.g.f. exp(arcsin(tanh(x))).
 * @author Sean A. Irvine
 */
public class A012123 extends EgfSequence {

  /** Construct the sequence. */
  public A012123() {
    super(0, "exp(asin(tanh(x)))");
  }
}
