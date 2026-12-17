package irvine.oeis.a191;

import irvine.oeis.gf.EgfSequence;

/**
 * A191424 E.g.f. exp(exp(1/2*x^2+1/6*x^3)-1).
 * @author Georg Fischer
 */
public class A191424 extends EgfSequence {

  /** Construct the sequence. */
  public A191424() {
    super(0, "exp(exp(x^2/2+x^3/6)-1)");
  }
}
