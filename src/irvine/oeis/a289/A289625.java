package irvine.oeis.a289;

import java.util.List;

import irvine.math.function.Functions;
import irvine.math.group.UnitGroup;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A289625 a(n) = prime factorization encoding of the structure of the multiplicative group of integers modulo n.
 * @author Gregory Morse
 */
public class A289625 extends LambdaSequence {

  static List<Z> invariantFactors(final long n) {
    return UnitGroup.invariantFactors(Z.valueOf(n));
  }

  /** Construct the sequence. */
  public A289625() {
    super(1, n -> {
      Z product = Z.ONE;
      final List<Z> orders = invariantFactors(n);
      for (int k = 0; k < orders.size(); ++k) {
        product = product.multiply(Functions.PRIME.z(k + 1).pow(orders.get(orders.size() - 1 - k)));
      }
      return product;
    });
  }
}
