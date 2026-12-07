package irvine.oeis.a224;

import irvine.oeis.gf.GfSequence;

/**
 * A224240 Number of rationally smooth Schubert varieties of type B_n (also type C_n).
 * @author Sean A. Irvine
 */
public class A224240 extends GfSequence {

  /** Construct the sequence. */
  public A224240() {
    super(0, "((1-8*x+23*x^2-29*x^3+14*x^4)+(2*x-6*x^2+7*x^3-2*x^4)*sqrt(1-4*x))/((1-x)^2 * (1-6*x+8*x^2-4*x^3))");
  }
}
