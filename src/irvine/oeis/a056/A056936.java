package irvine.oeis.a056;

import irvine.oeis.gf.GfSequence;

/**
 * A056936 Antichains (or order ideals) in the poset 2*3*4*n or size of the distributive lattice J(2*3*4*n).
 * @author Sean A. Irvine
 */
public class A056936 extends GfSequence {

  /** Construct the sequence. */
  public A056936() {
    super(0, "(1 + 465*x + 47592*x^2 + 1748958*x^3 + 29041479*x^4 + 247841715*x^5 + 1174289294*x^6 + 3238558178*x^7 + 5344047533*x^8 + 5344047533*x^9 + 3238558178*x^10 + 1174289294*x^11 + 247841715*x^12 + 29041479*x^13 + 1748958*x^14 + 47592*x^15 + 465*x^16 + x^17)/(1-x)^25");
  }
}
