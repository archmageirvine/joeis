package irvine.oeis.a368;

import irvine.oeis.gf.EgfSequence;

/**
 * A368444 Expansion of e.g.f. exp(x) / (1 + log(1 - 2*x)).
 * @author Georg Fischer
 */
public class A368444 extends EgfSequence {

  /** Construct the sequence. */
  public A368444() {
    super(0, "exp(x)/(1+log((1-(2*x))))");
  }
}
