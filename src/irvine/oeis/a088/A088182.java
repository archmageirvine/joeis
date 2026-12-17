package irvine.oeis.a088;

import irvine.oeis.gf.EgfSequence;

/**
 * A088182 E.g.f.: 1/(1-sinh(x)-x-x^2/2).
 *
 * E.g.f.: 1/(1-sinh(x)-x-x^2/2)
 * @author Georg Fischer
 */
public class A088182 extends EgfSequence {

  /** Construct the sequence. */
  public A088182() {
    super(1, "1/(((1-sinh(x))-x)-((x^2)/2))");
  }
}
