package irvine.oeis.a210;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A210495 Numbers n such that d(n)*n + 1 is prime, d(n) = number of divisors of n.
 * @author Gregory Morse
 */
public class A210495 extends FilterSequence {

  /** Construct the sequence. */
  public A210495() {
    super(1, new LambdaSequence(1, Z::valueOf), n -> n.multiply(Functions.SIGMA.z(0, n)).add(1).isProbablePrime());
  }
}
