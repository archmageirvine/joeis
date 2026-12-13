package irvine.oeis.a343;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A343300 a(n) is p1^1 + p2^2 + ... + pk^k where {p1,p2,...,pk} are the distinct prime factors in ascending order in the prime factorization of n.
 * @author Gregory Morse
 */
public class A343300 extends LambdaSequence {

  private static Z sum(final long n) {
    Z sum = Z.ZERO;
    int k = 0;
    for (final Z p : Jaguar.factor(n).toZArray()) {
      sum = sum.add(p.pow(++k));
    }
    return sum;
  }

  /** Construct the sequence. */
  public A343300() {
    super(1, A343300::sum);
  }
}
