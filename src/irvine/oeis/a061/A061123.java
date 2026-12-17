package irvine.oeis.a061;

import irvine.oeis.gf.EgfSequence;

/**
 * A061123 Number of degree-n permutations of order exactly 9.
 * @author Georg Fischer
 */
public class A061123 extends EgfSequence {

  /** Construct the sequence. */
  public A061123() {
    super(1, "-exp(x+1/3*x^3)+exp(x+1/3*x^3+1/9*x^9)");
  }
}
