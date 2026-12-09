package irvine.oeis.a156;

import irvine.oeis.GaussianBinomialTransforms;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A156825 Generalized q-Stirling 2nd numbers (see A022166):q=4;m=3; t1(n, k, q_) = (1/(q - 1)^k)*Sum[(-1)^(k - j)*Binomial[k + n, k -j]*q-Binomial[j + n, j, q - 1], {j, 0, k}].
 * j)*Binomial[k + n, k -j]*q-Binomial[j + n, j, q - 1], {j, 0, k}].
 * @author Gregory Morse
 */
public class A156825 extends LambdaTriangle {

  /** Construct the sequence. */
  public A156825() {
    super(0, (n, k) -> GaussianBinomialTransforms.stirling(n, k, 4));
  }
}
