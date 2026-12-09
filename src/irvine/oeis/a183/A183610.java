package irvine.oeis.a183;

import irvine.oeis.PartitionMultinomialPowers;
import irvine.oeis.triangle.LambdaArray;

/**
 * A183610 Rectangular table where T(n,k) is the sum of the n-th powers of the k-th row of multinomial coefficients in triangle A036038 for n&gt;=0, k&gt;=0, as read by antidiagonals.
 * in triangle A036038 for n&gt;=0, k&gt;=0, as read by antidiagonals.
 * @author Gregory Morse
 */
public class A183610 extends LambdaArray {

  /** Construct the sequence. */
  public A183610() {
    this(new PartitionMultinomialPowers());
  }

  private A183610(final PartitionMultinomialPowers model) {
    super(0, 0, 0, 1, (n, k) -> model.value(k, n));
  }
}
