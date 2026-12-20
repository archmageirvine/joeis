package irvine.oeis.a006;

import irvine.oeis.gf.EgfSequence;

/**
 * A006155 Expansion of e.g.f.: 1/(2-x-exp(x)).
 * @author Sean A. Irvine
 */
public class A006155 extends EgfSequence {

  /** Construct the sequence. */
  public A006155() {
    super(0, "1/(2-x-exp(x))");
  }
}
