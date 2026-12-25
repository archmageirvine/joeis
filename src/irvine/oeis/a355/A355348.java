package irvine.oeis.a355;

import irvine.oeis.gf.CatalanThetaSequence;

/**
 * A355348 G.f.: Sum_{n=-oo..+oo} x^(n*(n+1)/2) * C(x)^(3*n-3), where C(x) = 1 + x*C(x)^2 is the g.f. of the Catalan numbers (A000108).
 * @author Gregory Morse
 */
public class A355348 extends CatalanThetaSequence {

  /** Construct the sequence. */
  public A355348() {
    super(3, -3, false, false);
  }
}
