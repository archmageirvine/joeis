package irvine.oeis.a368;

import irvine.oeis.gf.EgfSequence;

/**
 * A368455 Expansion of e.g.f. 3*exp(-x) / (4 - exp(3*x)).
 * @author Georg Fischer
 */
public class A368455 extends EgfSequence {

  /** Construct the sequence. */
  public A368455() {
    super(0, "(3*exp((0-x)))/(4-exp((3*x)))");
  }
}
