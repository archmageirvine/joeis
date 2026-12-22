package irvine.oeis.a234;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A234852 Indices k of primes p=prime(k) such that prime(p)-p+1 is prime.
 * @author Gregory Morse
 */
public class A234852 extends FilterSequence {

  /** Construct the sequence. */
  public A234852() {
    super(1, new LambdaSequence(1, Z::valueOf), n ->
      Functions.PRIME.z(Functions.PRIME.z(n)).subtract(Functions.PRIME.z(n)).add(1).isProbablePrime());
  }
}
