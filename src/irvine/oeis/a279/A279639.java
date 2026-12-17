package irvine.oeis.a279;

import irvine.oeis.gf.EgfSequence;

/**
 * A279639 Exponential transform of the sixth powers A001014.
 *
 * E.g.f.: exp(exp(x)*(x^6+15*x^5+65*x^4+90*x^3+31*x^2+x))
 * @author Georg Fischer
 */
public class A279639 extends EgfSequence {

  /** Construct the sequence. */
  public A279639() {
    super(0, "exp((exp(x)*((((((x^6)+((15)*x^5))+((65)*x^4))+((90)*x^3))+((31)*x^2))+x)))");
  }
}
