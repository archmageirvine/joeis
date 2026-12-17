package irvine.oeis.a368;

import irvine.oeis.gf.EgfSequence;

/**
 * A368287 Expansion of e.g.f. exp(-2*x) / (1 + 2*log(1 - x)).
 * @author Georg Fischer
 */
public class A368287 extends EgfSequence {

  /** Construct the sequence. */
  public A368287() {
    super(0, "exp((0-(2*x)))/(1+(2*log((1-x))))");
  }
}
