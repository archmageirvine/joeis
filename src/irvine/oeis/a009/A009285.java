package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009285 Expansion of e.g.f. exp(x + tanh(x)).
 * @author Sean A. Irvine
 */
public class A009285 extends EgfSequence {

  /** Construct the sequence. */
  public A009285() {
    super(0, "exp((x+tanh(x)))");
  }
}
