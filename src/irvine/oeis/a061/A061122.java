package irvine.oeis.a061;

import irvine.oeis.gf.EgfSequence;

/**
 * A061122 Number of degree-n permutations of order exactly 8.
 * @author Georg Fischer
 */
public class A061122 extends EgfSequence {

  /** Construct the sequence. */
  public A061122() {
    super(1, "-exp(x+1/2*x^2+1/4*x^4)+exp(x+1/2*x^2+1/4*x^4+1/8*x^8)");
  }
}
