package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012009 Expansion of e.g.f. sech(log(cos(x))) (even exponents only).
 * @author Sean A. Irvine
 */
public class A012009 extends EgfSequence {

  /** Construct the sequence. */
  public A012009() {
    super(0, 2, "sech(log(cos(x)))");
  }
}
