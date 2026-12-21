package irvine.oeis.a056;

import irvine.oeis.gf.GfSequence;

/**
 * A056937 Number of antichains (or order ideals) in the poset 3*3*3*n or size of the distributive lattice J(3*3*3*n).
 * @author Sean A. Irvine
 */
public class A056937 extends GfSequence {

  /** Construct the sequence. */
  public A056937() {
    super(0, "(1 + 952*x + 184188*x^2 + 12244912*x^3 + 359894919*x^4 + 5411864870*x^5 + 45573450052*x^6 + 227827176138*x^7 + 702400467764*x^8 + 1368089160860*x^9 + 1706093544838*x^10 + 1368089160860*x^11 + 702400467764*x^12 + 227827176138*x^13 + 45573450052*x^14 + 5411864870*x^15 + 359894919*x^16 + 12244912*x^17 + 184188*x^18 + 952*x^19 + x^20)/(1-x)^28");
  }
}
