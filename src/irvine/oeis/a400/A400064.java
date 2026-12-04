package irvine.oeis.a400;

import irvine.oeis.gf.GfSequence;

/**
 * A400064 Number of n-step closed walks on the pyrochlore network.
 * @author Sean A. Irvine
 */
public class A400064 extends GfSequence {

  /** Construct the sequence. */
  public A400064() {
    super(0, "(1/(1+2*x) + A002895(x^2/(1-2*x)^2)/(1-2*x))/2");
  }
}
