package irvine.oeis.a368;

import irvine.oeis.gf.EgfSequence;

/**
 * A368176 Expansion of e.g.f. -log(1 - x * exp(2*x)).
 * @author Georg Fischer
 */
public class A368176 extends EgfSequence {

  /** Construct the sequence. */
  public A368176() {
    super(0, "0-log((1-(x*exp((2*x)))))");
  }
}
