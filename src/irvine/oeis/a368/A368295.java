package irvine.oeis.a368;

import irvine.oeis.gf.EgfSequence;

/**
 * A368295 Expansion of e.g.f. exp(-x) / (1 - x*exp(3*x)).
 * @author Georg Fischer
 */
public class A368295 extends EgfSequence {

  /** Construct the sequence. */
  public A368295() {
    super(0, "exp((0-x))/(1-(x*exp((3*x))))");
  }
}
