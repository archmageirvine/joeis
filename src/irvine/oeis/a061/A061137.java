package irvine.oeis.a061;

import irvine.oeis.gf.EgfSequence;

/**
 * A061137 Number of degree-n odd permutations of order dividing 6.
 * @author Georg Fischer
 */
public class A061137 extends EgfSequence {

  /** Construct the sequence. */
  public A061137() {
    super(0, "exp(x+x^3/3)*sinh(x^2/2+x^6/6)");
  }
}
