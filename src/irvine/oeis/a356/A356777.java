package irvine.oeis.a356;

import irvine.oeis.gf.CatalanThetaSequence;

/**
 * A356777 G.f.: Sum_{n=-oo..+oo} x^(n^2) * C(x)^(2*n-1), where C(x) = 1 + x*C(x)^2 is a g.f. of the Catalan numbers (A000108).
 * @author Gregory Morse
 */
public class A356777 extends CatalanThetaSequence {

  /** Construct the sequence. */
  public A356777() {
    super(2, -1, false, true);
  }
}
