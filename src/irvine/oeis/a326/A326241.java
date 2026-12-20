package irvine.oeis.a326;

import irvine.oeis.gf.EgfSequence;

/**
 * A326241 Number of degree-n even permutations of order dividing 12.
 * @author Georg Fischer
 * @author Sean A. Irvine
 */
public class A326241 extends EgfSequence {

  /** Construct the sequence. */
  public A326241() {
    super(0, "exp(x+x^3/3)*cosh(x^2/2+x^4/4+x^6/6+x^12/12)");
  }
}
