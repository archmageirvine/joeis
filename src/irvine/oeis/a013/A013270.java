package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013270 Expansion of e.g.f. sin(log(x+1) - arcsinh(x)).
 * @author Sean A. Irvine
 */
public class A013270 extends EgfSequence {

  /** Construct the sequence. */
  public A013270() {
    super(0, "sin((log(1+x)-asinh(x)))");
  }
}
