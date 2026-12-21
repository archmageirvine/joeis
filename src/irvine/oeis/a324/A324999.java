package irvine.oeis.a324;

import irvine.math.z.Binomial;
import irvine.oeis.triangle.LambdaArray;

/**
 * A324999 Array read by descending antidiagonals: A(n,k) is the number of oriented colorings of the facets (or vertices) of a regular n-dimensional simplex using up to k colors.
 * @author Gregory Morse
 */
public class A324999 extends LambdaArray {

  /** Construct the sequence. */
  public A324999() {
    super(1, 1, 1, -1, (n, k) -> Binomial.binomial(n + k, n + 1).add(Binomial.binomial(k.longValue(), n + 1)));
  }
}
