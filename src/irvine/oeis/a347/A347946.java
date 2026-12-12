package irvine.oeis.a347;

import irvine.math.group.PrimitiveRoots;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A347946 Products of nonprimitive roots of n, or 0 if n = 2 or has no primitive roots.
 * @author Gregory Morse
 */
public class A347946 extends LambdaSequence {

  /** Construct the sequence. */
  public A347946() {
    super(1, A347946::product);
  }

  private static Z product(final long n) {
    final PrimitiveRoots roots = new PrimitiveRoots(n);
    if (n == 2 || roots.count() == 0) {
      return Z.ZERO;
    }
    Z product = Z.ONE;
    for (long r = 2; r < n; ++r) {
      if (!roots.contains(r)) {
        product = product.multiply(r);
      }
    }
    return product;
  }
}
