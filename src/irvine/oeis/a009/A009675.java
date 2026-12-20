package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009675 Tan(sin(x)^2) = 2/2!*x^2 - 8/4!*x^4 + 272/6!*x^6 - 13568/8!*x^8 + ...
 * @author Sean A. Irvine
 */
public class A009675 extends EgfSequence {

  /** Construct the sequence. */
  public A009675() {
    super(0, 2, "tan(sin(x)^2)");
  }
}
