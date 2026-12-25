package irvine.oeis.a355;

import irvine.oeis.gf.CatalanThetaSequence;

/**
 * A355345 G.f.: Sum_{n=-oo..+oo} x^(n*(n+1)/2) * C(x)^(2*n-1), where C(x) = 1 + x*C(x)^2 is the g.f. of the Catalan numbers (A000108).
 * @author Gregory Morse
 */
public class A355345 extends CatalanThetaSequence {

  /** Construct the sequence. */
  public A355345() {
    super(2, -1, false, false);
  }
}
