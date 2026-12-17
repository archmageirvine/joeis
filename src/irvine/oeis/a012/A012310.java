package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012310 Expansion of e.g.f. arcsinh(arcsin(x) * log(x+1)).
 * @author Sean A. Irvine
 */
public class A012310 extends EgfSequence {

  /** Construct the sequence. */
  public A012310() {
    super(0, "asinh((asin(x)*log(1+x)))");
  }
}
