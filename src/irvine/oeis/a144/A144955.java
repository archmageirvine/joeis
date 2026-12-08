package irvine.oeis.a144;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.transform.BinomialTransformTerms;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A144955 Binomial transform of a modified version of A026729.
 * @author Gregory Morse
 */
public class A144955 extends LambdaTriangle {

  /** Construct the sequence. */
  public A144955() {
    super(0, (n, k) -> BinomialTransformTerms.weighted(n, 1, j -> k == 0 ? j <= 1 ? Z.ONE : Z.ZERO : Binomial.binomial(k, j - k - 1)));
  }
}
