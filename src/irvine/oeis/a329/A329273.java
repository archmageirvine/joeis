package irvine.oeis.a329;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A329273 a(1)=1. If n is prime, a(n)=0; if not, a(n) = (the smallest prime number greater than n) minus (the largest prime number smaller than n) minus 1.
 * @author Gregory Morse
 */
public class A329273 extends LambdaSequence {

  /** Construct the sequence. */
  public A329273() {
    super(1, n ->
      Z.valueOf(n).equals(Z.ONE) ? Z.ONE : (Z.valueOf(n).isProbablePrime() ? Z.ZERO : Functions.NEXT_PRIME.z(Z.valueOf(n).add(1).subtract(1)).subtract(Functions.PREV_PRIME.z(Z.valueOf(n).subtract(1).add(1))).subtract(1)));
  }
}
