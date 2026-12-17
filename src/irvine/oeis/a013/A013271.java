package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013271 Expansion of e.g.f. arcsin(log(x+1) - arcsinh(x)).
 * @author Sean A. Irvine
 */
public class A013271 extends EgfSequence {

  /** Construct the sequence. */
  public A013271() {
    super(0, "asin((log(1+x)-asinh(x)))");
  }
}
