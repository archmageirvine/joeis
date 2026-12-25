package irvine.oeis.a355;

import irvine.oeis.gf.CatalanThetaSequence;

/**
 * A355341 G.f.: A(x) = Sum_{n=-oo..+oo} x^(n*(n+1)/2) * C(x)^n, where C(x) = 1 + x*C(x)^2 is the g.f. of the Catalan numbers (A000108).
 * @author Gregory Morse
 */
public class A355341 extends CatalanThetaSequence {

  /** Construct the sequence. */
  public A355341() {
    super(1, 0, false, false);
  }
}
