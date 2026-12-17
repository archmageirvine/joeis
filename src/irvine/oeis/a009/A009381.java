package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009381 Expansion of log(1+tan(x)/cosh(x)).
 * @author Sean A. Irvine
 */
public class A009381 extends EgfSequence {

  /** Construct the sequence. */
  public A009381() {
    super(0, "log(1+(tan(x)/cosh(x)))");
  }
}
