package irvine.oeis.a035;

import irvine.oeis.gf.GfSequence;

/**
 * A035596 Number of points of L1 norm 2n in Barnes-Wall lattice BW_16.
 * @author Sean A. Irvine
 */
public class A035596 extends GfSequence {

  /** Construct the sequence. */
  public A035596() {
    super(0, "(((1+x)^16+7680*x^4*(1+x)^8+65536*x^8)/(1-x)^16+((1-x)/(1+x))^16)/2");
  }
}
