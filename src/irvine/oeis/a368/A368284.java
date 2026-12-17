package irvine.oeis.a368;

import irvine.oeis.gf.EgfSequence;

/**
 * A368284 Expansion of e.g.f. exp(-2*x) / (1 + log(1 - x)).
 * @author Georg Fischer
 */
public class A368284 extends EgfSequence {

  /** Construct the sequence. */
  public A368284() {
    super(0, "exp((0-(2*x)))/(1+log((1-x)))");
  }
}
