package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012131 Expansion of e.g.f. cosh(arcsin(tanh(x))) (even powers only).
 * @author Sean A. Irvine
 */
public class A012131 extends EgfSequence {

  /** Construct the sequence. */
  public A012131() {
    super(0, 2, "cosh(asin(tanh(x)))");
  }
}
