package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013228 Expansion of e.g.f. arcsinh(log(x+1) - arcsin(x)).
 * @author Sean A. Irvine
 */
public class A013228 extends EgfSequence {

  /** Construct the sequence. */
  public A013228() {
    super(0, "asinh((log(1+x)-asin(x)))");
  }
}
