package irvine.oeis.a064;

import irvine.oeis.gf.IntegerGfSequence;

/**
 * A064511 Ramanujan's function F_5(q).
 * @author Sean A. Irvine
 */
public class A064511 extends IntegerGfSequence {

  /** Construct the sequence. */
  public A064511() {
    super(0, "A010815(-x)^5/A010815(-x^5)+5*x*A010815(-x^5)^5/A010815(-x)");
  }
}
