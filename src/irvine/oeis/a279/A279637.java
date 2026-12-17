package irvine.oeis.a279;

import irvine.oeis.gf.EgfSequence;

/**
 * A279637 Exponential transform of the fourth powers A000583.
 * @author Georg Fischer
 */
public class A279637 extends EgfSequence {

  /** Construct the sequence. */
  public A279637() {
    super(0, "exp(exp(x)*(x^4+6*x^3+7*x^2+x))");
  }
}
