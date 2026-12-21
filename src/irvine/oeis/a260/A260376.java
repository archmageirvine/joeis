package irvine.oeis.a260;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A260376 Values of n such that prime(prime(n)) + n is a prime number.
 * @author Gregory Morse
 */
public class A260376 extends FilterSequence {

  /** Construct the sequence. */
  public A260376() {
    super(1, new LambdaSequence(1, Z::valueOf), n -> Functions.PRIME.z(Functions.PRIME.z(n)).add(n).isProbablePrime());
  }
}
