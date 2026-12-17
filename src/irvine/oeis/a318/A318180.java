package irvine.oeis.a318;

import irvine.oeis.gf.EgfSequence;

/**
 * A318180 Expansion of e.g.f. exp((1 - exp(-5*x))/5).
 * @author Georg Fischer
 */
public class A318180 extends EgfSequence {

  /** Construct the sequence. */
  public A318180() {
    super(0, "exp((1-exp(-5*x))/5)");
  }
}
