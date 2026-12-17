package irvine.oeis.a009;

import irvine.oeis.gf.ShiftedEgfSequence;

/**
 * A009687 Expansion of e.g.f. tan(sinh(x)*sin(x))/2 in odd powers of x^2.
 * @author Sean A. Irvine
 */
public class A009687 extends ShiftedEgfSequence {

  /** Construct the sequence. */
  public A009687() {
    super(0, 2, 4, "(tan((sinh(x)*sin(x))))/2");
  }
}
