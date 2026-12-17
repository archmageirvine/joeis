package irvine.oeis.a368;

import irvine.oeis.gf.EgfSequence;

/**
 * A368293 Expansion of e.g.f. exp(2*x) / (1 - x*exp(3*x)).
 * @author Georg Fischer
 */
public class A368293 extends EgfSequence {

  /** Construct the sequence. */
  public A368293() {
    super(0, "exp((2*x))/(1-(x*exp((3*x))))");
  }
}
