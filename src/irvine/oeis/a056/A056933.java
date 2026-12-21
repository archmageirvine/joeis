package irvine.oeis.a056;

import irvine.oeis.gf.GfSequence;

/**
 * A056933 Antichains (or order ideals) in the poset 2*2*6*n or size of the distributive lattice J(2*2*6*n).
 * @author Sean A. Irvine
 */
public class A056933 extends GfSequence {

  /** Construct the sequence. */
  public A056933() {
    super(0, "(1+311*x+22800*x^2+627610*x^3+8016456*x^4+53401316*x^5+198847086*x^6+431290333*x^7+556994682*x^8+431290333*x^9+198847086*x^10+53401316*x^11+8016456*x^12+627610*x^13+22800*x^14+311*x^15+x^16)/(1-x)^25");
  }
}
