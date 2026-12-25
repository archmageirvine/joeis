package irvine.oeis.a381;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.DivisorAggregate;

/**
 * A381925 Positive integers k which have at least one divisor d for which tau(k) = sigma(d).
 * @author Gregory Morse
 */
public class A381925 extends FilterSequence {

  /** Construct the sequence. */
  public A381925() {
    super(1, new LambdaSequence(1, Z::valueOf), k -> is(k.longValueExact()));
  }

  private static boolean is(final long n) {
    return DivisorAggregate.sum(Z.valueOf(n), d -> Functions.SIGMA.z(Math.toIntExact(1), d).compareTo(Functions.SIGMA.z(Math.toIntExact(0), Z.valueOf(n))) == 0
      ? Z.ONE
      : Z.ZERO).compareTo(Z.ZERO) != 0;
  }
}
