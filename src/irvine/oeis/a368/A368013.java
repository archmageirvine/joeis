package irvine.oeis.a368;

import irvine.oeis.gf.EgfSequence;

/**
 * A368013 Expansion of e.g.f. 1/(1 - exp(x) + exp(2*x)).
 * @author Georg Fischer
 */
public class A368013 extends EgfSequence {

  /** Construct the sequence. */
  public A368013() {
    super(0, "1/((1-exp(x))+exp((2*x)))");
  }
}
