package irvine.oeis.a368;

import irvine.oeis.gf.EgfSequence;

/**
 * A368317 Expansion of e.g.f. exp(4*x) / (2 - exp(x)).
 * @author Georg Fischer
 */
public class A368317 extends EgfSequence {

  /** Construct the sequence. */
  public A368317() {
    super(0, "exp((4*x))/((2*x^0)-exp(x))");
  }
}
