package irvine.oeis.a368;

import irvine.oeis.gf.EgfSequence;

/**
 * A368292 Expansion of e.g.f. exp(x) / (1 - x*exp(3*x)).
 * @author Georg Fischer
 */
public class A368292 extends EgfSequence {

  /** Construct the sequence. */
  public A368292() {
    super(0, "exp(x)/(1-(x*exp((3*x))))");
  }
}
