package irvine.oeis.a337;

import irvine.oeis.gf.EgfSequence;

/**
 * A337060 E.g.f.: 1 / (1 + x^2/2 + log(1 - x)).
 *
 * E.g.f.: 1 / (1 + x^2/2 + log(1 - x))
 * @author Georg Fischer
 */
public class A337060 extends EgfSequence {

  /** Construct the sequence. */
  public A337060() {
    super(0, "1/((1+((x^2)/2))+log((1-x)))");
  }
}
