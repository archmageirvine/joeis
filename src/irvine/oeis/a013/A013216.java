package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013216 Expansion of e.g.f. arcsinh(log(x+1) - sin(x)).
 * @author Sean A. Irvine
 */
public class A013216 extends EgfSequence {

  /** Construct the sequence. */
  public A013216() {
    super(0, "asinh((log(1+x)-sin(x)))");
  }
}
