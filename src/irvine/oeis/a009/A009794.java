package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009794 Expansion of tanh(sin(x))*exp(x).
 * @author Sean A. Irvine
 */
public class A009794 extends EgfSequence {

  /** Construct the sequence. */
  public A009794() {
    super(0, "tanh(sin(x))*exp(x)");
  }
}
