package irvine.oeis.a025;

import irvine.oeis.gf.GfSequence;

/**
 * A025242 Generalized Catalan numbers A(x)^2 -(1+x)^2*A(x) +x*(2+x+x^2) =0.
 * @author Sean A. Irvine
 */
public class A025242 extends GfSequence {

  /** Construct the sequence. */
  public A025242() {
    super(1, "((1+x)^2-sqrt((1+x)^4-4*x*(2+x+x^2)))/2");
  }
}
