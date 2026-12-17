package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009257 Expansion of e.g.f. exp(tanh(log(1+x))).
 * @author Sean A. Irvine
 */
public class A009257 extends EgfSequence {

  /** Construct the sequence. */
  public A009257() {
    super(0, "exp(tanh(log(1+x)))");
  }
}
