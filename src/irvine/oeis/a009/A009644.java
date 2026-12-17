package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009644 Expansion of tan(log(1+x))*exp(x).
 * @author Sean A. Irvine
 */
public class A009644 extends EgfSequence {

  /** Construct the sequence. */
  public A009644() {
    super(0, "tan(log(1+x))*exp(x)");
  }
}
