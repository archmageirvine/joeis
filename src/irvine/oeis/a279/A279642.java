package irvine.oeis.a279;

import irvine.oeis.gf.EgfSequence;

/**
 * A279642 Exponential transform of the ninth powers A001017.
 *
 * E.g.f.: exp(exp(x)*(x^9+36*x^8+462*x^7+2646*x^6+6951*x^5+7770*x^4 +3025*x^3 +255*x^2+x))
 * @author Georg Fischer
 */
public class A279642 extends EgfSequence {

  /** Construct the sequence. */
  public A279642() {
    super(0, "exp((exp(x)*(((((((((x^9)+((36)*x^8))+((462)*x^7))+((2646)*x^6))+((6951)*x^5))+((7770)*x^4))+((3025)*x^3))+((255)*x^2))+x)))");
  }
}
