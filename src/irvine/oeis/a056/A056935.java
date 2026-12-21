package irvine.oeis.a056;

import irvine.oeis.gf.GfSequence;

/**
 * A056935 Antichains (or order ideals) in the poset 2*3*3*n or size of the distributive lattice J(2*3*3*n).
 * @author Sean A. Irvine
 */
public class A056935 extends GfSequence {

  /** Construct the sequence. */
  public A056935() {
    super(0, "(1+156*x+5636*x^2+73196*x^3+416449*x^4+1145140*x^5+1596600*x^6+1145140*x^7+416449*x^8+73196*x^9+5636*x^10+156*x^11+x^12)/(1-x)^19");
  }
}
