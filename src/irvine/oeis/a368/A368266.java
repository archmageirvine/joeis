package irvine.oeis.a368;

import irvine.oeis.gf.EgfSequence;

/**
 * A368266 Expansion of e.g.f. exp(-2*x) / (1 - x*exp(x)).
 * @author Georg Fischer
 */
public class A368266 extends EgfSequence {

  /** Construct the sequence. */
  public A368266() {
    super(0, "exp((0-(2*x)))/(1-(x*exp(x)))");
  }
}
