package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009443 Expansion of log(1+x/cosh(x)).
 * @author Sean A. Irvine
 */
public class A009443 extends EgfSequence {

  /** Construct the sequence. */
  public A009443() {
    super(0, "log(1+(x/cosh(x)))");
  }
}
