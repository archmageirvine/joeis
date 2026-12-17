package irvine.oeis.a279;

import irvine.oeis.gf.EgfSequence;

/**
 * A279643 Exponential transform of the tenth powers A008454.
 *
 * E.g.f.: exp(exp(x)*(x^10+45*x^9+750*x^8+5880*x^7+22827*x^6+42525*x^5 +34105*x^4 +9330*x^3 +511*x^2+x))
 * @author Georg Fischer
 */
public class A279643 extends EgfSequence {

  /** Construct the sequence. */
  public A279643() {
    super(0, "exp((exp(x)*((((((((((x^10)+((45)*x^9))+((750)*x^8))+((5880)*x^7))+((22827)*x^6))+((42525)*x^5))+((34105)*x^4))+((9330)*x^3))+((511)*x^2))+x)))");
  }
}
