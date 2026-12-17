package irvine.oeis.a222;

import irvine.oeis.gf.EgfSequence;

/**
 * A222636 Poly-Cauchy numbers c_n^(-3).
 * @author Georg Fischer
 */
public class A222636 extends EgfSequence {

  /** Construct the sequence. */
  public A222636() {
    super(0, "(1+x)*(1+7*log(1+x)+6*log(1+x)^2+log(1+x)^3)");
  }
}
