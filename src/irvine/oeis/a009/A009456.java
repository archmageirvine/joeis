package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009456 Expansion of sin(log(1+x))*cosh(x).
 * @author Sean A. Irvine
 */
public class A009456 extends EgfSequence {

  /** Construct the sequence. */
  public A009456() {
    super(0, "sin(log(1+x))*cosh(x)");
  }
}
