package irvine.oeis.a279;

import irvine.oeis.gf.EgfSequence;

/**
 * A279640 Exponential transform of the seventh powers A001015.
 *
 * E.g.f.: exp(exp(x)*(x^7+21*x^6+140*x^5+350*x^4+301*x^3+63*x^2+x))
 * @author Georg Fischer
 */
public class A279640 extends EgfSequence {

  /** Construct the sequence. */
  public A279640() {
    super(0, "exp((exp(x)*(((((((x^7)+((21)*x^6))+((140)*x^5))+((350)*x^4))+((301)*x^3))+((63)*x^2))+x)))");
  }
}
