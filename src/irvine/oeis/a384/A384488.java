package irvine.oeis.a384;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.DivisorAggregate;

/**
 * A384488 Numbers k having a divisor d such that d - k/d is prime.
 * @author Gregory Morse
 */
public class A384488 extends FilterSequence {

  /** Construct the sequence. */
  public A384488() {
    super(1, new LambdaSequence(1, Z::valueOf), k -> is(k.longValueExact()));
  }

  private static boolean is(final long n) {
    return DivisorAggregate.sum(Z.valueOf(n), d -> d.subtract(Z.valueOf(n).divide(d)).abs().isProbablePrime()
      ? Z.ONE
      : Z.ZERO).compareTo(Z.ZERO) != 0;
  }
}
