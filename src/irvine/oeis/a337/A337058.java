package irvine.oeis.a337;

import irvine.oeis.gf.EgfSequence;

/**
 * A337058 E.g.f.: 1 / (2 + x^2/2 - exp(x)).
 *
 * E.g.f.: 1 / (2 + x^2/2 - exp(x))
 * @author Georg Fischer
 */
public class A337058 extends EgfSequence {

  /** Construct the sequence. */
  public A337058() {
    super(0, "1/((2+((x^2)/2))-exp(x))");
  }
}
