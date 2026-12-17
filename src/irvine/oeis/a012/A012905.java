package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012905 Expansion of e.g.f: arcsinh(arcsin(x)+log(x+1))=2*x-1/2!*x^2-5/3!*x^3+18/4!*x^4+171/5!*x^5...
 * @author Sean A. Irvine
 */
public class A012905 extends EgfSequence {

  /** Construct the sequence. */
  public A012905() {
    super(0, "asinh((asin(x)+log(1+x)))");
  }
}
