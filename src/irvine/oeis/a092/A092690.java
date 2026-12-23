package irvine.oeis.a092;

import irvine.oeis.gf.EgfSequence;

/**
 * A092690 Row sums of triangle A092689, which is related to the central trinomial coefficients (A002426).
 * @author Sean A. Irvine
 */
public class A092690 extends EgfSequence {

  /** Construct the sequence. */
  public A092690() {
    super(0, "exp(x)*((1+x)*BesselI0(2*x)+x*BesselI1(2*x))");
  }
}
