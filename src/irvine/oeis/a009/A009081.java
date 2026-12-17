package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009081 E.g.f. is cos(tan(x)/cos(x)), coefficients of even powers of x.
 * @author Sean A. Irvine
 */
public class A009081 extends EgfSequence {

  /** Construct the sequence. */
  public A009081() {
    super(0, 2, "cos((tan(x)/cos(x)))");
  }
}
