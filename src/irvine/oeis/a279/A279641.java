package irvine.oeis.a279;

import irvine.oeis.gf.EgfSequence;

/**
 * A279641 Exponential transform of the eighth powers A001016.
 *
 * E.g.f.: exp(exp(x)*(x^8+28*x^7+266*x^6+1050*x^5+1701*x^4+966*x^3 +127*x^2 +x))
 * @author Georg Fischer
 */
public class A279641 extends EgfSequence {

  /** Construct the sequence. */
  public A279641() {
    super(0, "exp((exp(x)*((((((((x^8)+((28)*x^7))+((266)*x^6))+((1050)*x^5))+((1701)*x^4))+((966)*x^3))+((127)*x^2))+x)))");
  }
}
