package irvine.oeis.a258;

import java.util.ArrayList;
import java.util.List;

import irvine.factor.factor.Jaguar;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.recur.HeinzPartitionRows;

/**
 * A258119 Triangle T(n,k) in which the n-th row lists in increasing order the Heinz numbers of all perfect partitions of n.
 * @author Gregory Morse
 */
public class A258119 extends HeinzPartitionRows {

  /** Construct the sequence. */
  public A258119() {
    super(0, A258119::row);
  }

  private static void collect(final long left, final long place, final Z product, final List<Z> result) {
    if (left == 1) {
      result.add(product);
      return;
    }
    final Z prime = Functions.PRIME.z(place);
    for (final Z factor : Jaguar.factor(left).divisors()) {
      final long d = factor.longValueExact();
      if (d > 1) {
        collect(left / d, place * d, product.multiply(prime.pow(d - 1)), result);
      }
    }
  }

  private static List<Z> row(final int n) {
    final List<Z> row = new ArrayList<>();
    collect(n + 1L, 1, Z.ONE, row);
    row.sort(Z::compareTo);
    return row;
  }
}
