package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009790 Expansion of tanh(sin(log(1+x))).
 * @author Sean A. Irvine
 */
public class A009790 extends EgfSequence {

  /** Construct the sequence. */
  public A009790() {
    super(0, "tanh(sin(log(1+x)))");
  }
}
