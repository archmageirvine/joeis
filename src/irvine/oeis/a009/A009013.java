package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009013 Expansion of E.g.f.: 1/(cosh(x)*cos(x)) (only powers that are multiples of 4).
 * @author Sean A. Irvine
 */
public class A009013 extends EgfSequence {

  /** Construct the sequence. */
  public A009013() {
    super(0, 4, "1/(cos(x)*cosh(x))");
  }
}
