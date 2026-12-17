package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012761 Expansion of e.g.f. arctanh(cosh(x) * log(x+1)).
 * @author Sean A. Irvine
 */
public class A012761 extends EgfSequence {

  /** Construct the sequence. */
  public A012761() {
    super(0, "atanh((cosh(x)*log(1+x)))");
  }
}
