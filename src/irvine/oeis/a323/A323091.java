package irvine.oeis.a323;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

import irvine.math.partition.FactorizationProfile;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A323091 Number of strict knapsack factorizations of n.
 * @author Gregory Morse
 */
public class A323091 extends LambdaSequence {

  private static Z weight(final List<Z> factors) {
    final Set<Z> products = new HashSet<>();
    products.add(Z.ONE);
    for (final Z d : factors) {
      for (final Z p : List.copyOf(products)) {
        if (!products.add(p.multiply(d))) {
          return Z.ZERO;
        }
      }
    }
    return Z.ONE;
  }

  /** Construct the sequence. */
  public A323091() {
    super(1, n -> FactorizationProfile.sum(Z.valueOf(n), A323091::weight));
  }
}
