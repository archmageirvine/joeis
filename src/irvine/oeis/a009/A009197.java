package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009197 Expansion of exp(log(1+x)/cosh(x)).
 * @author Sean A. Irvine
 */
public class A009197 extends EgfSequence {

  /** Construct the sequence. */
  public A009197() {
    super(0, "exp((log(1+x)/cosh(x)))");
  }
}
