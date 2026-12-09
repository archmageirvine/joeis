package irvine.oeis.a156;

import irvine.oeis.GaussianBinomialTransforms;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A156823 Triangle T(n,k,2) read by rows (generalized q-Stirling numbers of second kind): T(n, k, q_) = (1/(q - 1)^k)*Sum[(-1)^(k - j)*q*Binomial[k + n, k -j] - Binomial[j + n, j, q - 1], {j, 0, k}], with q=2, where Binomial[,] is the Gaussian q-binomial coefficient as in A022166.
 * 1)^k)*Sum[(-1)^(k - j)*q*Binomial[k + n, k -j] - Binomial[j + n, j, q - 1], {j, 0, k}], with q=2, where
 * Binomial[,] is the Gaussian q-binomial coefficient as in A022166.
 * @author Gregory Morse
 */
public class A156823 extends LambdaTriangle {

  /** Construct the sequence. */
  public A156823() {
    super(0, (n, k) -> GaussianBinomialTransforms.stirling(n, k, 2));
  }
}
