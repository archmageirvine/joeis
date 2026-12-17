package irvine.oeis.a368;

import irvine.oeis.gf.EgfSequence;

/**
 * A368273 Expansion of e.g.f. exp(-2*x) / (1 + x*exp(x)).
 * @author Georg Fischer
 */
public class A368273 extends EgfSequence {

  /** Construct the sequence. */
  public A368273() {
    super(0, "exp((0-(2*x)))/(1+(x*exp(x)))");
  }
}
