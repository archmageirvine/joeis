package irvine.oeis.a368;

import irvine.oeis.gf.EgfSequence;

/**
 * A368288 Expansion of e.g.f. exp(2*x) / (1 - log(1+x)).
 * @author Georg Fischer
 */
public class A368288 extends EgfSequence {

  /** Construct the sequence. */
  public A368288() {
    super(0, "exp((2*x))/(1-log((1+x)))");
  }
}
