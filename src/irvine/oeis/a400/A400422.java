package irvine.oeis.a400;

import irvine.oeis.CirculantPermanent;
import irvine.oeis.LambdaSequence;

/**
 * A400422 a(n) is the permanent of the (n+1) X (n+1) circulant matrix whose rows are formed by successively rotating the vector (binomial(n,0), ..., binomial(n,n)) right.
 * @author Gregory Morse
 */
public class A400422 extends LambdaSequence {

  /** Construct the sequence. */
  public A400422() {
    super(0, n -> CirculantPermanent.binomialRow(Math.toIntExact(n)));
  }
}
