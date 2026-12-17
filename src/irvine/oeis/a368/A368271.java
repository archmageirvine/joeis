package irvine.oeis.a368;

import irvine.oeis.gf.EgfSequence;

/**
 * A368271 Expansion of e.g.f. exp(2*x) / (1 + x*exp(x)).
 * @author Georg Fischer
 */
public class A368271 extends EgfSequence {

  /** Construct the sequence. */
  public A368271() {
    super(0, "exp((2*x))/(1+(x*exp(x)))");
  }
}
