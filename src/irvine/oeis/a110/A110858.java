package irvine.oeis.a110;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A110858 Triangle read by rows: number of order-preserving partial transformations (of an n-element chain) of width and waist both equal to r (width(alpha) = |Dom(alpha)| and waist(alpha) = max(Im(alpha))).
 * @author Gregory Morse
 */
public class A110858 extends LambdaTriangle {

  /** Construct the sequence. */
  public A110858() {
    super(0, (n, k) -> k == 0 ? Z.ONE : Binomial.binomial(n, k).multiply(Binomial.binomial(2L * k - 2, k - 1)));
  }
}
