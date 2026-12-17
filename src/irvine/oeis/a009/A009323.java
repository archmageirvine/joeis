package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009323 Expansion of log(1+log(1+x)/cosh(x)).
 * @author Sean A. Irvine
 */
public class A009323 extends EgfSequence {

  /** Construct the sequence. */
  public A009323() {
    super(0, "log(1+(log(1+x)/cosh(x)))");
  }
}
