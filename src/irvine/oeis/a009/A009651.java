package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009651 Expansion of tan(log(1+x)*exp(x)).
 * @author Sean A. Irvine
 */
public class A009651 extends EgfSequence {

  /** Construct the sequence. */
  public A009651() {
    super(0, "tan(log(1+x)*exp(x))");
  }
}
