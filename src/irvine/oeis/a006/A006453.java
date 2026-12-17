package irvine.oeis.a006;

import irvine.oeis.gf.EgfSequence;

/**
 * A006453 Expansion of 1/sqrt(1 - 12x + x^2).
 * @author Sean A. Irvine
 */
public class A006453 extends EgfSequence {

  /** Construct the sequence. */
  public A006453() {
    super(0, "1/sqrt(1-12*x+x^2)");
  }
}
