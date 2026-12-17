package irvine.oeis.a341;

import irvine.oeis.gf.EgfSequence;

/**
 * A341586 E.g.f.: (exp(1 - exp(x)) - 1)^2 / 2.
 * @author Georg Fischer
 */
public class A341586 extends EgfSequence {

  /** Construct the sequence. */
  public A341586() {
    super(2, "(exp(1-exp(x))-1)^2/2");
  }
}
