package irvine.oeis.a357;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.DivisorAggregate;

/**
 * A357462 Numbers whose sum of deficient divisors is equal to their sum of nondeficient divisors.
 * @author Gregory Morse
 */
public class A357462 extends FilterSequence {

  /** Construct the sequence. */
  public A357462() {
    super(1, new LambdaSequence(1, Z::valueOf), k -> is(k.longValueExact()));
  }

  private static boolean is(final long n) {
    return DivisorAggregate.sum(Z.valueOf(n), d -> Functions.SIGMA.z(1, d).compareTo(Z.TWO.multiply(d)) < 0
      ? d
      : d.negate()).compareTo(Z.ZERO) == 0;
  }
}
