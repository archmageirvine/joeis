package irvine.oeis.a223;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A223456 Composite numbers whose number of proper divisors has a prime number of proper divisors.
 * @author Gregory Morse
 */
public class A223456 extends FilterSequence {

  /** Construct the sequence. */
  public A223456() {
    super(1, new LambdaSequence(1, Z::valueOf), n ->
      Functions.SIGMA.z(0, Functions.SIGMA.z(0, n).subtract(1)).subtract(1).isProbablePrime());
  }
}
