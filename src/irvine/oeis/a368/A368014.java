package irvine.oeis.a368;

import irvine.oeis.gf.EgfSequence;

/**
 * A368014 Expansion of e.g.f. 1/(1 - exp(x) + exp(3*x)).
 * @author Georg Fischer
 */
public class A368014 extends EgfSequence {

  /** Construct the sequence. */
  public A368014() {
    super(0, "1/((1-exp(x))+exp((3*x)))");
  }
}
