package irvine.oeis.a223;

import irvine.oeis.gf.EgfSequence;

/**
 * A223901 Poly-Cauchy numbers of the second kind hat c_n^(-3).
 * @author Georg Fischer
 */
public class A223901 extends EgfSequence {

  /** Construct the sequence. */
  public A223901() {
    super(0, "(1-7*log(1+x)+6*log(1+x)^2-log(1+x)^3)/(1+x)");
  }
}
