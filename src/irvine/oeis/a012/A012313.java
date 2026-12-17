package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012313 Expansion of e.g.f.: cosh(arcsin(x)*log(x+1)).
 * @author Sean A. Irvine
 */
public class A012313 extends EgfSequence {

  /** Construct the sequence. */
  public A012313() {
    super(0, "cosh((asin(x)*log(1+x)))");
  }
}
