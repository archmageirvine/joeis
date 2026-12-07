package irvine.oeis.a124;

import irvine.oeis.PrependSequence;
import irvine.oeis.a097.A097610;

/**
 * A124027 G. J. Chaitin's numbers of s-expressions of size n are given by the coefficients of polynomials p(k, x) satisfying p(k, x) = Sum[p(j, x)*p(k - j, x), {j, 2, k - 1}]. The coefficients of these polynomials give the triangle shown here.
 * @author Gregory Morse
 */
public class A124027 extends PrependSequence {

  /** Construct the sequence. */
  public A124027() {
    // The rows for p(0,x)=0 and p(1,x)=x precede the Motzkin
    // polynomial rows p(n+2,x). The exponent counts horizontal steps.
    super(1, new A097610(), 0, 0, 1);
  }
}
