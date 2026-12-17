package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012578 Expansion of e.g.f. arcsinh(arcsinh(x) * log(x+1)).
 * @author Sean A. Irvine
 */
public class A012578 extends EgfSequence {

  /** Construct the sequence. */
  public A012578() {
    super(0, "asinh((asinh(x)*log(1+x)))");
  }
}
