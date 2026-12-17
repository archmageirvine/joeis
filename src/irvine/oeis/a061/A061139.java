package irvine.oeis.a061;

import irvine.oeis.gf.EgfSequence;

/**
 * A061139 Number of degree-n odd permutations of order exactly 6.
 * @author Georg Fischer
 */
public class A061139 extends EgfSequence {

  /** Construct the sequence. */
  public A061139() {
    super(0, "-1/2*exp(x+1/2*x^2)+1/2*exp(x-1/2*x^2)+1/2*exp(x+1/2*x^2+1/3*x^3+1/6*x^6)-1/2*exp(x-1/2*x^2+1/3*x^3-1/6*x^6)");
  }
}
