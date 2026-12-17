package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009391 Expansion of log(1 + tanh(x))/cos(x).
 * @author Sean A. Irvine
 */
public class A009391 extends EgfSequence {

  /** Construct the sequence. */
  public A009391() {
    super(0, "log(1+tanh(x))/cos(x)");
  }
}
