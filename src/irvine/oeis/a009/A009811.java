package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009811 Expansion of tanh(tan(x))*sin(x).
 * @author Sean A. Irvine
 */
public class A009811 extends EgfSequence {

  /** Construct the sequence. */
  public A009811() {
    super(0, 2, "tanh(tan(x))*sin(x)");
  }
}
