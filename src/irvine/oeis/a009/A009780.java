package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009780 Expansion of tanh(log(1+x))/cos(x).
 * @author Sean A. Irvine
 */
public class A009780 extends EgfSequence {

  /** Construct the sequence. */
  public A009780() {
    super(0, "tanh(log(1+x))/cos(x)");
  }
}
