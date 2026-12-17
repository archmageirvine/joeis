package irvine.oeis.a323;

import irvine.oeis.gf.EgfSequence;

/**
 * A323630 Expansion of e.g.f. exp(log(1 - x)^2/2)/(1 - x). This is also the transform of the involution numbers given by the signless Stirling cycle numbers.
 *
 * E.g.f.: exp(log(1 - x)^2/2)/(1 - x)
 * @author Georg Fischer
 */
public class A323630 extends EgfSequence {

  /** Construct the sequence. */
  public A323630() {
    super(0, "exp(((log((1-x))^2)/2))/(1-x)");
  }
}
