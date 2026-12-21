package irvine.oeis.a056;

import irvine.oeis.gf.GfSequence;

/**
 * A056934 Antichains (or order ideals) in the poset 2*2*7*n or size of the distributive lattice J(2*2*7*n).
 * @author Sean A. Irvine
 */
public class A056934 extends GfSequence {

  /** Construct the sequence. */
  public A056934() {
    super(0, "(1+511*x+60712*x^2+2714270*x^3+57032629*x^4+638560313*x^5+4117337871*x^6+16072347337*x^7+39220740235*x^8+60991983461*x^9+60991983461*x^10+39220740235*x^11+16072347337*x^12+4117337871*x^13+638560313*x^14+57032629*x^15+2714270*x^16+60712*x^17+511*x^18+x^19)/(1-x)^29");
  }
}
