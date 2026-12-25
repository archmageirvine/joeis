package irvine.oeis.a274;

import irvine.math.function.Functions;
import irvine.math.q.Q;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A274918 Numbers n such that the sum of numbers less than n that do not divide n is odd.
 * @author Gregory Morse
 */
public class A274918 extends FilterSequence {

  /** Construct the sequence. */
  public A274918() {
    super(1, new LambdaSequence(1, Z::valueOf), k -> is(k.longValueExact()));
  }

  private static boolean is(final long n) {
    return new Q(Z.valueOf(n).multiply(Z.valueOf(n).add(Z.ONE))).divide(new Q(Z.TWO)).floor().subtract(Functions.SIGMA.z(1, Z.valueOf(n))).mod(Z.TWO).compareTo(Z.ONE) == 0;
  }
}
