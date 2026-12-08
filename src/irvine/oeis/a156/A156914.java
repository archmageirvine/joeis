package irvine.oeis.a156;

import irvine.math.z.Binomial;
import irvine.oeis.triangle.LambdaArray;

/**
 * A156914 Square array T(n, k) = q-binomial(2*n, n, k+1), read by antidiagonals.
 * @author Gregory Morse
 */
public class A156914 extends LambdaArray {

  /** Construct the sequence. */
  public A156914() {
    super(0, (n, k) -> k == 0 ? Binomial.binomial(2L * n, n) : Binomial.gaussianBinomial(2L * n, n, k + 1L));
  }
}
