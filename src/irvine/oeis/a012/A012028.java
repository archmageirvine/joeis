package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012028 Expansion of e.g.f. sec(sin(arctan(x))) = 1/cos(x/sqrt(1+x^2)) (even powers only).
 * @author Sean A. Irvine
 */
public class A012028 extends EgfSequence {

  /** Construct the sequence. */
  public A012028() {
    super(0, 2, "sec(sin(atan(x)))");
  }
}
