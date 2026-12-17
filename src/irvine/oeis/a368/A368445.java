package irvine.oeis.a368;

import irvine.oeis.gf.EgfSequence;

/**
 * A368445 Expansion of e.g.f. exp(x) / (1 + log(1 - 3*x)).
 * @author Georg Fischer
 */
public class A368445 extends EgfSequence {

  /** Construct the sequence. */
  public A368445() {
    super(0, "exp(x)/(1+log((1-(3*x))))");
  }
}
