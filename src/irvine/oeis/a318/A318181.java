package irvine.oeis.a318;

import irvine.oeis.gf.EgfSequence;

/**
 * A318181 Expansion of e.g.f. exp((1 - exp(-6*x))/6).
 * @author Georg Fischer
 */
public class A318181 extends EgfSequence {

  /** Construct the sequence. */
  public A318181() {
    super(0, "exp((1-exp(-6*x))/6)");
  }
}
