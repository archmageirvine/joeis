package irvine.oeis.a374;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.DivisorAggregate;

/**
 * A374198 After initial 1, numbers k such that at least one of their divisors is a multiply-perfect number (A007691) larger than one.
 * @author Gregory Morse
 */
public class A374198 extends FilterSequence {

  /** Construct the sequence. */
  public A374198() {
    super(1, new LambdaSequence(1, Z::valueOf), k -> is(k.longValueExact()));
  }

  private static boolean is(final long n) {
    return n == 1 || DivisorAggregate.sum(Z.valueOf(n), d -> d.compareTo(Z.ONE) > 0
      ? Z.valueOf(Functions.SIGMA.z(1, d).mod(d).compareTo(Z.ZERO) == 0
      ? 1
      : 0)
      : Z.ZERO).compareTo(Z.ZERO) > 0;
  }
}
