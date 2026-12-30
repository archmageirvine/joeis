package irvine.oeis.a350;

import irvine.math.z.Binomial;
import irvine.math.z.Integers;
import irvine.math.z.Z;
import irvine.oeis.triangle.LambdaArray;

/**
 * A350470 Array read by ascending antidiagonals. T(n, k) = J(k, n) where J are the Jacobsthal polynomials.
 * @author Gregory Morse
 */
public class A350470 extends LambdaArray {

  /** Construct the sequence. */
  public A350470() {
    super(0, 0, 0, 1, (n, k) -> Integers.SINGLETON.sum(0, k / 2, i ->
      Binomial.binomial(k - i, i).multiply(Z.valueOf(2L * n).pow(i))));
  }
}
