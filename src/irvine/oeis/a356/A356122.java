package irvine.oeis.a356;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A356122 Number of Lucas divisors of the n-th Lucas number.
 * @author Gregory Morse
 */
public class A356122 extends LambdaSequence {

  /** Construct the sequence. */
  public A356122() {
    super(0, n -> n == 0 ? Z.TWO : Functions.SIGMA0.z(n >> Long.numberOfTrailingZeros(n)).add(n % 3 == 0 ? 1 : 0).add((n & 1) == 0 ? 1 : 0));
  }
}
