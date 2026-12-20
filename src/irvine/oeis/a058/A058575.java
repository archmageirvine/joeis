package irvine.oeis.a058;

import irvine.oeis.gf.EgfSequence;

/**
 * A058575 The sequence S defined in A058562.
 * @author Sean A. Irvine
 */
public class A058575 extends EgfSequence {

  /** Construct the sequence. */
  public A058575() {
    // Put t = x + 2S. Then x = 3t + 2 - 2 exp(t).
    super(0, "(reversion(3*x+2-2*exp(x))-x)/2");
  }
}
