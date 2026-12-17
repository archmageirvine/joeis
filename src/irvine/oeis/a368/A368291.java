package irvine.oeis.a368;

import irvine.oeis.gf.EgfSequence;

/**
 * A368291 Expansion of e.g.f. exp(x) / (1 - x*exp(2*x)).
 * @author Georg Fischer
 */
public class A368291 extends EgfSequence {

  /** Construct the sequence. */
  public A368291() {
    super(0, "exp(x)/(1-(x*exp((2*x))))");
  }
}
