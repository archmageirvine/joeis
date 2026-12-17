package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009457 Expansion of sin(log(1+x))*exp(x).
 * @author Sean A. Irvine
 */
public class A009457 extends EgfSequence {

  /** Construct the sequence. */
  public A009457() {
    super(0, "sin(log(1+x))*exp(x)");
  }
}
