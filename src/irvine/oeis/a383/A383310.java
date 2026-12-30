package irvine.oeis.a383;

import irvine.math.function.Functions;
import irvine.math.partition.FactorizationProfile;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.RestrictedFactorizationSequence;

/**
 * A383310 Number of ways to choose a strict multiset partition of a factorization of n into factors &gt; 1.
 * @author Gregory Morse
 */
public class A383310 extends LambdaSequence {

  protected A383310(final RestrictedFactorizationSequence blocks) {
    super(1, n -> FactorizationProfile.sum(Z.valueOf(n), parts -> {
      // Relabel distinct factors by consecutive primes, preserving multiplicities.
      Z product = Z.ONE;
      Z prev = Z.ZERO;
      int k = 0;
      for (final Z d : parts) {
        if (!d.equals(prev)) {
          ++k;
          prev = d;
        }
        product = product.multiply(Functions.PRIME.z(k));
      }
      return blocks.a(product);
    }));
  }

  /** Construct the sequence. */
  public A383310() {
    this(new RestrictedFactorizationSequence(d -> true, true));
  }
}
