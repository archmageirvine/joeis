package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009537 Expansion of sin(x)*cosh(log(1+x)).
 * @author Sean A. Irvine
 */
public class A009537 extends EgfSequence {

  /** Construct the sequence. */
  public A009537() {
    super(0, "cosh(log(1+x))*sin(x)");
  }
}
