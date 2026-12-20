package irvine.oeis.a326;

import irvine.oeis.gf.EgfSequence;

/**
 * A326242 Number of degree-n odd permutations of order dividing 12.
 * @author Georg Fischer
 * @author Sean A. Irvine
 */
public class A326242 extends EgfSequence {

  /** Construct the sequence. */
  public A326242() {
    super(0, "exp(x+x^3/3)*sinh(x^2/2+x^4/4+x^6/6+x^12/12)");
  }
}
