package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013276 Expansion of e.g.f. arcsinh(log(x+1) - arcsinh(x)).
 * @author Sean A. Irvine
 */
public class A013276 extends EgfSequence {

  /** Construct the sequence. */
  public A013276() {
    super(0, "asinh((log(1+x)-asinh(x)))");
  }
}
