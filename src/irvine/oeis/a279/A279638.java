package irvine.oeis.a279;

import irvine.oeis.gf.EgfSequence;

/**
 * A279638 Exponential transform of the fifth powers A000584.
 * @author Georg Fischer
 */
public class A279638 extends EgfSequence {

  /** Construct the sequence. */
  public A279638() {
    super(0, "exp(exp(x)*(x^5+10*x^4+25*x^3+15*x^2+x))");
  }
}
