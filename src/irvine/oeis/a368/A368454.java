package irvine.oeis.a368;

import irvine.oeis.gf.EgfSequence;

/**
 * A368454 Expansion of e.g.f. 2*exp(-x) / (3 - exp(2*x)).
 * @author Georg Fischer
 */
public class A368454 extends EgfSequence {

  /** Construct the sequence. */
  public A368454() {
    super(0, "(2*exp((0-x)))/(3-exp((2*x)))");
  }
}
