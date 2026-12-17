package irvine.oeis.a368;

import irvine.oeis.gf.EgfSequence;

/**
 * A368016 Expansion of e.g.f. exp(exp(x) - exp(2*x)).
 * @author Georg Fischer
 */
public class A368016 extends EgfSequence {

  /** Construct the sequence. */
  public A368016() {
    super(0, "exp((exp(x)-exp((2*x))))");
  }
}
