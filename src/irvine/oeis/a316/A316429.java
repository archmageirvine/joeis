package irvine.oeis.a316;

import java.util.NavigableSet;

import irvine.factor.factor.Jaguar;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.recur.BoundedHeinzSequence;

/**
 * A316429 Heinz numbers of integer partitions whose length is equal to their LCM.
 * @author Gregory Morse
 */
public class A316429 extends BoundedHeinzSequence {

  private static void search(final int remaining, final Z[] parts, final int k, final long lcm,
                             final Z product, final Z lower, final Z upper, final NavigableSet<Z> results) {
    if (remaining == 0) {
      if (lcm == parts[parts.length - 1].longValueExact() && product.compareTo(lower) > 0) {
        results.add(product);
      }
      return;
    }
    if (k == parts.length) {
      return;
    }
    final long part = parts[k].longValueExact();
    final Z prime = Functions.PRIME.z(part);
    if (product.multiply(prime.pow(remaining)).compareTo(upper) > 0) {
      return;
    }
    search(remaining, parts, k + 1, lcm, product, lower, upper, results);
    Z value = product;
    final long nextLcm = Functions.LCM.l(lcm, part);
    for (int j = 1; j <= remaining; ++j) {
      value = value.multiply(prime);
      if (value.compareTo(upper) > 0) {
        break;
      }
      search(remaining - j, parts, k + 1, nextLcm, value, lower, upper, results);
    }
  }

  @Override
  protected void collect(final Z lower, final Z upper, final NavigableSet<Z> results) {
    for (int length = 1; length < upper.bitLength(); ++length) {
      search(length, Jaguar.factor(length).divisorsSorted(), 0, 1, Z.ONE, lower, upper, results);
    }
  }
}
