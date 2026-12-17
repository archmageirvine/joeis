package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012027 E.g.f. cosh(sin(arctan(x))) = cosh(x/sqrt(1+x^2)) (even powers only).
 * @author Sean A. Irvine
 */
public class A012027 extends EgfSequence {

  /** Construct the sequence. */
  public A012027() {
    super(0, 2, "cosh(sin(atan(x)))");
  }
}
