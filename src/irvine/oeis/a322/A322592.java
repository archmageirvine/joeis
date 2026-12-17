package irvine.oeis.a322;

import irvine.math.group.UnitGroup;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.RestrictedGrowthTransformSequence;

/**
 * A322592 Lexicographically earliest such sequence a that for all i, j, a(i) = a(j) =&gt; f(i) = f(j), where f(n) = 0 for odd primes, and f(n) = A289625(n) for any other number.
 * @author Gregory Morse
 */
public class A322592 extends RestrictedGrowthTransformSequence {

  /**
   * Encode the invariant factors without constructing the large prime powers of A289625.
   * @param n positive modulus
   * @return a positive key for the isomorphism class of the unit group
   */
  public static Z unitGroupKey(final long n) {
    Z key = Z.ONE;
    for (final Z order : UnitGroup.invariantFactors(Z.valueOf(n))) {
      // Each order is at most n, so it fits in one digit in base 2^64.
      key = key.shiftLeft(Long.SIZE).add(order);
    }
    return key;
  }

  /** Construct the sequence. */
  public A322592() {
    super(1, new LambdaSequence(1, n -> n > 2 && Z.valueOf(n).isPrime() ? Z.ZERO : unitGroupKey(n)));
  }
}
