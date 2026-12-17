package irvine.oeis.a012;

import irvine.oeis.gf.ShiftedEgfSequence;

/**
 * A012853 Expansion of sec(x)^2+sech(x)^2 in powers of x^4.
 * @author Sean A. Irvine
 */
public class A012853 extends ShiftedEgfSequence {

  /** Construct the sequence. */
  public A012853() {
    super(0, 2, 4, "log((sec(x)*cosh(x)))");
  }
}
