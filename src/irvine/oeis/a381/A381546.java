package irvine.oeis.a381;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.DivisorAggregate;

/**
 * A381546 Numbers with an odd number of abundant divisors.
 * @author Gregory Morse
 */
public class A381546 extends FilterSequence {

  /** Construct the sequence. */
  public A381546() {
    super(1, new LambdaSequence(1, Z::valueOf), k -> is(k.longValueExact()));
  }

  private static boolean is(final long n) {
    return DivisorAggregate.sum(Z.valueOf(n), d -> Z.valueOf(Functions.SIGMA.z(1, d).compareTo(Z.TWO.multiply(d)) > 0
      ? 1
      : 0)).mod(Z.TWO).compareTo(Z.ONE) == 0;
  }
}
