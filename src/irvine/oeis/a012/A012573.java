package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012573 Expansion of e.g.f. sin(arcsinh(x) * log(x+1)).
 * @author Sean A. Irvine
 */
public class A012573 extends EgfSequence {

  /** Construct the sequence. */
  public A012573() {
    super(0, "sin((asinh(x)*log(1+x)))");
  }
}
