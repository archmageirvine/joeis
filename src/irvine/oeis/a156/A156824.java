package irvine.oeis.a156;

import irvine.oeis.GaussianBinomialTransforms;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A156824 Generalized q-Stirling 2nd numbers (see A022166):q=3;m=2; t1(n, k, q_) = (1/(q - 1)^k)*Sum[(-1)^(k - j)*Binomial[k + n, k -j]*q-Binomial[j + n, j, q - 1], {j, 0, k}].
 * j)*Binomial[k + n, k -j]*q-Binomial[j + n, j, q - 1], {j, 0, k}].
 * @author Gregory Morse
 */
public class A156824 extends LambdaTriangle {

  /** Construct the sequence. */
  public A156824() {
    super(0, (n, k) -> GaussianBinomialTransforms.stirling(n, k, 3));
  }
}
