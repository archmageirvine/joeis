package irvine.oeis.a355;

import irvine.oeis.gf.CatalanThetaSequence;

/**
 * A355864 G.f.: Sum_{n=-oo..+oo} x^(n*(n+1)/2) * C(x)^(4*n-6), where C(x) = 1 + x*C(x)^2 is the g.f. of the Catalan numbers (A000108).
 * @author Gregory Morse
 */
public class A355864 extends CatalanThetaSequence {

  /** Construct the sequence. */
  public A355864() {
    super(4, -6, false, false);
  }
}
