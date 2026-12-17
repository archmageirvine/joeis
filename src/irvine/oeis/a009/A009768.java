package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009768 Expansion of e.g.f. tanh(exp(x)*x).
 * @author Sean A. Irvine
 */
public class A009768 extends EgfSequence {

  /** Construct the sequence. */
  public A009768() {
    super(0, "tanh((x*exp(x)))");
  }
}
