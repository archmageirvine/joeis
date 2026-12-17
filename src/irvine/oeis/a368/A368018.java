package irvine.oeis.a368;

import irvine.oeis.gf.EgfSequence;

/**
 * A368018 Expansion of e.g.f. exp(exp(2*x) - exp(3*x)).
 * @author Georg Fischer
 */
public class A368018 extends EgfSequence {

  /** Construct the sequence. */
  public A368018() {
    super(0, "exp((exp((2*x))-exp((3*x))))");
  }
}
