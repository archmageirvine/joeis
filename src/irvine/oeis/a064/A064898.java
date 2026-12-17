package irvine.oeis.a064;

import irvine.oeis.gf.EgfSequence;

/**
 * A064898 Stirling transform of derangements numbers.
 *
 * E.g.f.: exp(-(exp(x)-1))/(2-exp(x))
 * @author Georg Fischer
 */
public class A064898 extends EgfSequence {

  /** Construct the sequence. */
  public A064898() {
    super(0, "exp((-(exp(x)-1)))/(2-exp(x))");
  }
}
