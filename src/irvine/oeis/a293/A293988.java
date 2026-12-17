package irvine.oeis.a293;

import irvine.oeis.gf.EgfSequence;

/**
 * A293988 E.g.f.: exp((1/(1-x)^9 - 1)/9).
 * @author Georg Fischer
 */
public class A293988 extends EgfSequence {

  /** Construct the sequence. */
  public A293988() {
    super(0, "exp((1/(1-x)^9-1)/9)");
  }
}
