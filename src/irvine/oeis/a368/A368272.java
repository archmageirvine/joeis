package irvine.oeis.a368;

import irvine.oeis.gf.EgfSequence;

/**
 * A368272 Expansion of e.g.f. exp(-x) / (1 + x*exp(x)).
 * @author Georg Fischer
 */
public class A368272 extends EgfSequence {

  /** Construct the sequence. */
  public A368272() {
    super(0, "exp((0-x))/(1+(x*exp(x)))");
  }
}
