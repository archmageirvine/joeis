package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012576 Expansion of e.g.f. arctan(arcsinh(x) * log(x+1)).
 * @author Sean A. Irvine
 */
public class A012576 extends EgfSequence {

  /** Construct the sequence. */
  public A012576() {
    super(0, "atan((asinh(x)*log(1+x)))");
  }
}
