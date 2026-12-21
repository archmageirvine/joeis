package irvine.oeis.a317;

import irvine.math.z.Z;
import irvine.oeis.a215.A215366;

/**
 * A317552 Irregular triangle where T(n,k) is the sum of coefficients in the expansion of p(y) in terms of Schur functions, where p is power-sum symmetric functions and y is the integer partition with Heinz number A215366(n,k).
 * @author Gregory Morse
 */
public class A317552 extends A215366 {

  /** Construct the sequence. */
  public A317552() {
    super(1);
  }

  @Override
  protected Z entry(final int n, final int[] p, final Z h) {
    // The character sum counts square roots of permutations of type p.
    Z product = Z.ONE;
    for (int j = 0; j < p.length; ) {
      final int length = p[j];
      final int start = j++;
      Z prev = Z.ONE;
      Z count = (length & 1) == 0 ? Z.ZERO : Z.ONE;
      while (j < p.length && p[j] == length) {
        final Z pairs = prev.multiply((long) length * (j - start));
        prev = count;
        count = (length & 1) == 0 ? pairs : pairs.add(count);
        ++j;
      }
      product = product.multiply(count);
    }
    return product;
  }
}
