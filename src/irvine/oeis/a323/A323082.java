package irvine.oeis.a323;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.RestrictedGrowthTransformSequence;

/**
 * A323082 Lexicographically earliest such sequence a that a(i) = a(j) =&gt; f(i) = f(j) for all i, j, where f(n) = -(n mod 2) if n is a prime, and f(n) = A300840(n) for any other number.
 * @author Gregory Morse
 */
public class A323082 extends RestrictedGrowthTransformSequence {

  /** Construct the sequence. */
  public A323082() {
    // Equality after the Fermi-Dirac shift ignores only the factor 2 corresponding to the low bit of its exponent.
    super(1, new LambdaSequence(1, n -> Z.valueOf(Z.valueOf(n).isPrime() ? -(n % 2) : (Long.numberOfTrailingZeros(n) & 1) != 0 ? n / 2 : n)));
  }
}
