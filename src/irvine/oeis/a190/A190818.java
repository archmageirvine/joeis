package irvine.oeis.a190;

import irvine.oeis.gf.EgfSequence;

/**
 * A190818 Expansion of e.g.f.: 1/(1-2*tanh(x)).
 * @author Georg Fischer
 */
public class A190818 extends EgfSequence {

  /** Construct the sequence. */
  public A190818() {
    super(0, "1/(1-2*tanh(x))");
  }
}
