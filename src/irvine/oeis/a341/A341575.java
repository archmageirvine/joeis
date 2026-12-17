package irvine.oeis.a341;

import irvine.oeis.gf.EgfSequence;

/**
 * A341575 E.g.f.: log(1 - log(1 - x))^2 / 2.
 * @author Georg Fischer
 */
public class A341575 extends EgfSequence {

  /** Construct the sequence. */
  public A341575() {
    super(2, "log(1-log(1-x))^2/2");
  }
}
