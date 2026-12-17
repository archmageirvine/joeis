package irvine.oeis.a368;

import irvine.oeis.gf.EgfSequence;

/**
 * A368015 Expansion of e.g.f. 1/(1 - exp(2*x) + exp(3*x)).
 * @author Georg Fischer
 */
public class A368015 extends EgfSequence {

  /** Construct the sequence. */
  public A368015() {
    super(0, "1/((1-exp((2*x)))+exp((3*x)))");
  }
}
