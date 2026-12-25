package irvine.oeis.a175;

import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.DivisorAggregate;

/**
 * A175837 (2n-1)-abundant numbers.
 * @author Gregory Morse
 */
public class A175837 extends FilterSequence {

  /** Construct the sequence. */
  public A175837() {
    super(1, new LambdaSequence(1, Z::valueOf), k -> is(k.longValueExact()));
  }

  private static boolean is(final long n) {
    return DivisorAggregate.sum(Z.valueOf(n), d -> d.compareTo(Z.valueOf(n)) < 0
      ? Z.TWO.multiply(d).subtract(Z.ONE)
      : Z.ZERO).compareTo(Z.TWO.multiply(Z.valueOf(n)).subtract(Z.ONE)) > 0;
  }
}
