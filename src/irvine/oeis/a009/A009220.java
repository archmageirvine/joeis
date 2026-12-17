package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009220 Sum(a(n)*x^n/n!) = exp(sinh(sinh(x))).
 * @author Sean A. Irvine
 */
public class A009220 extends EgfSequence {

  /** Construct the sequence. */
  public A009220() {
    super(0, "exp(sinh(sinh(x)))");
  }
}
