package irvine.oeis.a356;

import irvine.oeis.gf.CatalanThetaSequence;

/**
 * A356779 G.f.: Sum_{n=-oo..+oo} x^(n^2) * C(x)^(6*n-9), where C(x) = 1 + x*C(x)^2 is the g.f. of the Catalan numbers (A000108).
 * @author Gregory Morse
 */
public class A356779 extends CatalanThetaSequence {

  /** Construct the sequence. */
  public A356779() {
    super(6, -9, false, true);
  }
}
