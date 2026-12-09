package irvine.oeis.a108;

import irvine.math.z.Binomial;
import irvine.oeis.transform.BinomialTransformTerms;
import irvine.oeis.triangle.LambdaTriangle;

/**
 * A108290 Triangle, read by rows, such that row n equals the inverse binomial transform of row n of table A060543, where A060543(n,k) = C(n+n*k+k, n*k+k).
 * where A060543(n,k) = C(n+n*k+k, n*k+k).
 * @author Gregory Morse
 */
public class A108290 extends LambdaTriangle {

  /** Construct the sequence. */
  public A108290() {
    super(0, (n, k) -> BinomialTransformTerms.weighted(k, -1, j -> Binomial.binomial(n + (n + 1L) * j, n)));
  }
}
