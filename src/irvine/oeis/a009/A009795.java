package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009795 Expansion of tanh(sin(x))*sin(x).
 * @author Sean A. Irvine
 */
public class A009795 extends EgfSequence {

  /** Construct the sequence. */
  public A009795() {
    super(0, 2, "tanh(sin(x))*sin(x)");
  }
}
