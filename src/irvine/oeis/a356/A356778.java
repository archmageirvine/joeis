package irvine.oeis.a356;

import irvine.oeis.gf.CatalanThetaSequence;

/**
 * A356778 G.f.: Sum_{n=-oo..+oo} x^(n^2) * C(x)^(4*n-4), where C(x) = 1 + x*C(x)^2 is the g.f. of the Catalan numbers (A000108).
 * @author Gregory Morse
 */
public class A356778 extends CatalanThetaSequence {

  /** Construct the sequence. */
  public A356778() {
    super(4, -4, false, true);
  }
}
