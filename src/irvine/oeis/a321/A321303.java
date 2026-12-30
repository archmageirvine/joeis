package irvine.oeis.a321;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A321303 a(n) = floor(d(n) * n^(11/2)) where d(n) is the number of divisors of n.
 * @author Gregory Morse
 */
public class A321303 extends LambdaSequence {

  /** Construct the sequence. */
  public A321303() {
    super(1, n -> Z.valueOf(n).pow(11).multiply(Functions.SIGMA0.z(n).square()).sqrt());
  }
}
