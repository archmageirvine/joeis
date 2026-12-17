package irvine.oeis.a337;

import irvine.oeis.gf.EgfSequence;

/**
 * A337061 E.g.f.: 1 / (1 + x^3/3 + log(1 - x)).
 *
 * E.g.f.: 1 / (1 + x^3/3 + log(1 - x))
 * @author Georg Fischer
 */
public class A337061 extends EgfSequence {

  /** Construct the sequence. */
  public A337061() {
    super(0, "1/((1+((x^3)/3))+log((1-x)))");
  }
}
