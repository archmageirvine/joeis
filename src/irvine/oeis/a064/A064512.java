package irvine.oeis.a064;

import irvine.oeis.gf.IntegerGfSequence;

/**
 * A064512 Ramanujan's function F_7(q).
 * @author Sean A. Irvine
 */
public class A064512 extends IntegerGfSequence {

  /** Construct the sequence. */
  public A064512() {
    super(0, "A010815(-x)^7/A010815(-x^7)+7*x^2*A010815(-x^7)^7/A010815(-x)+7*x*A010815(-x)^3*A010815(-x^7)^3");
  }
}
