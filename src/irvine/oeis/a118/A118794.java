package irvine.oeis.a118;

import irvine.oeis.gf.EgfSequence;

/**
 * A118794 E.g.f.: 1 - exp((-1 + sqrt(5 - 4*exp(x)) )/2).
 * @author Georg Fischer
 */
public class A118794 extends EgfSequence {

  /** Construct the sequence. */
  public A118794() {
    super(0, "1-exp((sqrt(5-4*exp(x))-1)/2)");
  }
}
