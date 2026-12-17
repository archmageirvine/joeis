package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009400 Expansion of log(1+tanh(x)/cos(x)).
 * @author Sean A. Irvine
 */
public class A009400 extends EgfSequence {

  /** Construct the sequence. */
  public A009400() {
    super(0, "log(1+(tanh(x)/cos(x)))");
  }
}
