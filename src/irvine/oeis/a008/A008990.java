package irvine.oeis.a008;

import irvine.oeis.gf.EgfSequence;

/**
 * A008990 Numerators of sequence having sqrt(cos(x)) as e.g.f. (even-indexed coefficients only).
 * @author Sean A. Irvine
 */
public class A008990 extends EgfSequence {

  /** Construct the sequence. */
  public A008990() {
    super(0, 2, "sqrt(cos(x))");
  }
}
