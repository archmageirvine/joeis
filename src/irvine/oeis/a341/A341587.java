package irvine.oeis.a341;

import irvine.oeis.gf.EgfSequence;

/**
 * A341587 E.g.f.: log(1 + log(1 - x))^2 / 2.
 * @author Georg Fischer
 */
public class A341587 extends EgfSequence {

  /** Construct the sequence. */
  public A341587() {
    super(2, "log(1+log(1-x))^2/2");
  }
}
