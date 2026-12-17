package irvine.oeis.a368;

import irvine.oeis.gf.EgfSequence;

/**
 * A368446 Expansion of e.g.f. exp(-x) / (1 + log(1 - 2*x)).
 * @author Georg Fischer
 */
public class A368446 extends EgfSequence {

  /** Construct the sequence. */
  public A368446() {
    super(0, "exp((0-x))/(1+log((1-(2*x))))");
  }
}
