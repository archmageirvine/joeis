package irvine.oeis.a355;

import irvine.oeis.gf.CatalanThetaSequence;

/**
 * A355342 G.f.: A(x) = Sum_{n=-oo..+oo} (-1)^n * x^(n*(n+1)/2) * C(x)^n, where C(x) = 1 + x*C(x)^2 is the g.f. of the Catalan numbers (A000108).
 * @author Gregory Morse
 */
public class A355342 extends CatalanThetaSequence {

  /** Construct the sequence. */
  public A355342() {
    super(1, 0, true, false);
  }
}
